package WithDependencyInjection.repositories;


import WithDependencyInjection.Comment;

public interface CommentRepository {
    void storeComment(Comment comment);
}
