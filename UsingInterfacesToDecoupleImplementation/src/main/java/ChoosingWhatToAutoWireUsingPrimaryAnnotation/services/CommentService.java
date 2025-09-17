package ChoosingWhatToAutoWireUsingPrimaryAnnotation.services;



import ChoosingWhatToAutoWireUsingPrimaryAnnotation.Comment;
import ChoosingWhatToAutoWireUsingPrimaryAnnotation.proxies.CommentNotificationProxy;
import ChoosingWhatToAutoWireUsingPrimaryAnnotation.repositories.CommentRepository;
import org.springframework.stereotype.Component;

@Component
public class CommentService {
    private  final CommentRepository commentRepository;
    private final CommentNotificationProxy commentNotificationProxy;

    public CommentService(CommentRepository commentRepository, CommentNotificationProxy commentNotificationProxy){
        this.commentRepository = commentRepository;
        this.commentNotificationProxy = commentNotificationProxy;
    }

    public void publishComment(Comment comment){
        commentRepository.storeComment(comment);
        commentNotificationProxy.sendComment(comment);
    }
}
