package ChoosingWhatToAutoWireUsingPrimaryAnnotation.repositories;


import ChoosingWhatToAutoWireUsingPrimaryAnnotation.Comment;
import org.springframework.stereotype.Component;

@Component
public class DBCommentRepository implements CommentRepository {
    @Override
    public void storeComment(Comment comment) {
        System.out.println("Storing Comment: " + comment.getText());
    }
}
