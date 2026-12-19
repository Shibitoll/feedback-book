<!DOCTYPE html>
<html lang="uk">
<head>
    <meta charset="UTF-8">
    <title>Підтвердження реєстрації</title>
</head>
<body style="font-family: Arial, sans-serif; line-height: 1.6; color: #333; background-color: #f4f4f4; padding: 20px;">
    <div style="max-width: 600px; margin: 0 auto; background: #ffffff; border-radius: 8px; padding: 25px; border: 1px solid #e0e0e0;">
        <h2 style="margin-top: 0; color: #222;">Підтвердження облікового запису</h2>
        <p>Вітаємо, <b>${email}</b>!</p>
        <p>Для завершення реєстрації та активації вашого профілю у каталозі книг перейдіть за посиланням нижче:</p>
        <p style="margin: 24px 0;">
            <a href="${confirmUrl}"
               style="display: inline-block; background-color: #28a745; color: #ffffff; text-decoration: none; padding: 12px 22px; border-radius: 6px; font-weight: bold;">
                Підтвердити акаунт
            </a>
        </p>
        <p style="font-size: 13px; color: #555;">
            Якщо кнопка не працює, скопіюйте це посилання у браузер:<br>
            <a href="${confirmUrl}">${confirmUrl}</a>
        </p>
    </div>
</body>
</html>
