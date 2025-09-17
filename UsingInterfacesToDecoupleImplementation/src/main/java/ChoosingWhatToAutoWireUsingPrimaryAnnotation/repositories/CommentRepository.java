package ChoosingWhatToAutoWireUsingPrimaryAnnotation.repositories;


import ChoosingWhatToAutoWireUsingPrimaryAnnotation.Comment;

public interface CommentRepository {
    void storeComment(Comment comment);
}
