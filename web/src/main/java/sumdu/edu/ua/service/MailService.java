package sumdu.edu.ua.service;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.http.HttpEntity;
import org.springframework.http.HttpHeaders;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;
import org.springframework.web.client.RestTemplate;
import sumdu.edu.ua.core.domain.BookEntity;
import sumdu.edu.ua.core.port.MailPort;

import java.time.Instant;
import java.util.Date;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

@Service
public class MailService implements MailPort {

    private static final Logger log = LoggerFactory.getLogger(MailService.class);
    private static final String RESEND_API_URL = "https://api.resend.com/emails";

    private final EmailTemplateProcessor templateProcessor;
    private final RestTemplate restTemplate;

    @Value("${mail.resend.api-key:}")
    private String resendApiKey;

    @Value("${mail.resend.from:Book App <onboarding@resend.dev>}")
    private String mailFrom;

    @Value("${app.mail.admin:admin@example.com}")
    private String adminEmail;

    @Value("${app.base-url:http://localhost:8080}")
    private String appBaseUrl;

    public MailService(EmailTemplateProcessor templateProcessor) {
        this.templateProcessor = templateProcessor;
        this.restTemplate = new RestTemplate();
    }

    public void sendNewBookEmail(BookEntity book) {
        try {
            Map<String, Object> model = new HashMap<>();
            model.put("title", book.getTitle());
            model.put("author", book.getAuthor());
            model.put("year", book.getYear());
            model.put("added", Date.from(Instant.now()));

            String html = templateProcessor.process("new_book.ftl", model);
            sendViaResend(adminEmail, "Нова книга в каталозі", html);
        } catch (Exception e) {
            log.error("Failed to send new book email to {}", adminEmail, e);
        }
    }

    @Override
    public void sendVerificationEmail(String email, String token) {
        try {
            String baseUrl = appBaseUrl.endsWith("/")
                    ? appBaseUrl.substring(0, appBaseUrl.length() - 1)
                    : appBaseUrl;
            String confirmUrl = baseUrl + "/confirm?token=" + token;

            Map<String, Object> model = new HashMap<>();
            model.put("email", email);
            model.put("confirmUrl", confirmUrl);

            String html = templateProcessor.process("verify.ftl", model);
            sendViaResend(email, "Підтвердження реєстрації", html);
        } catch (Exception e) {
            log.error("Failed to send verification email to {}", email, e);
        }
    }

    private void sendViaResend(String to, String subject, String html) {
        if (resendApiKey == null || resendApiKey.isBlank()) {
            log.warn("RESEND_API_KEY is not configured. Skipping email to {} (subject='{}')", to, subject);
            return;
        }

        HttpHeaders headers = new HttpHeaders();
        headers.setContentType(MediaType.APPLICATION_JSON);
        headers.setBearerAuth(resendApiKey.trim());
        headers.set("User-Agent", "feedback-book-app/1.0");

        Map<String, Object> payload = Map.of(
                "from", mailFrom,
                "to", List.of(to),
                "subject", subject,
                "html", html
        );

        var request = new HttpEntity<>(payload, headers);
        ResponseEntity<String> response = restTemplate.postForEntity(RESEND_API_URL, request, String.class);
        log.info("Email sent via Resend to {} (subject='{}', status={})", to, subject, response.getStatusCode());
    }
}