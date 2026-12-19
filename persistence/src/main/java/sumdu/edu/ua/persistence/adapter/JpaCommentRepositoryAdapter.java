package sumdu.edu.ua.persistence.adapter;

import org.springframework.stereotype.Component;
import org.springframework.transaction.annotation.Transactional;
import sumdu.edu.ua.core.domain.BookEntity;
import sumdu.edu.ua.core.domain.CommentEntity;
import sumdu.edu.ua.core.domain.UserEntity;
import sumdu.edu.ua.core.port.CommentRepositoryPort;
import sumdu.edu.ua.persistence.repository.BookRepository;
import sumdu.edu.ua.persistence.repository.CommentRepository;
import sumdu.edu.ua.persistence.repository.UserRepository;

import java.time.LocalDateTime;
import java.util.List;

@Component
public class JpaCommentRepositoryAdapter implements CommentRepositoryPort {

    private final CommentRepository commentRepository;
    private final BookRepository bookRepository;
    private final UserRepository userRepository;

    public JpaCommentRepositoryAdapter(
            CommentRepository commentRepository,
            BookRepository bookRepository,
            UserRepository userRepository) {
        this.commentRepository = commentRepository;
        this.bookRepository = bookRepository;
        this.userRepository = userRepository;
    }

    @Override
    @Transactional
    public void delete(long bookId, long commentId) {
        commentRepository.deleteById(commentId);
    }

    @Override
    @Transactional
    public void addComment(long bookId, long userId, String content) {
        BookEntity book = bookRepository.findById(bookId)
                .orElseThrow(() -> new IllegalArgumentException("Book not found with id: " + bookId));
        UserEntity user = userRepository.findById(userId)
                .orElseThrow(() -> new IllegalArgumentException("User not found with id: " + userId));

        CommentEntity comment = new CommentEntity();
        comment.setBook(book);
        comment.setUser(user);
        comment.setText(content);
        comment.setCreatedAt(LocalDateTime.now());

        commentRepository.save(comment);
    }

    @Override
    public List<CommentEntity> findByBookId(long bookId) {
        return commentRepository.findByBookId(bookId);
    }

    @Override
    public List<CommentEntity> findByUserId(long userId) {
        return commentRepository.findByUserId(userId);
    }
}