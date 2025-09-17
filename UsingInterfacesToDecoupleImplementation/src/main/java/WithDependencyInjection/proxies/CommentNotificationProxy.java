package WithDependencyInjection.proxies;


import WithDependencyInjection.Comment;

public interface CommentNotificationProxy {
    void sendComment(Comment comment);
}
