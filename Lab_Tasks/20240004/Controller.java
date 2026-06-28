public class Controller {

    public Post createPost(User user, String content) {
        return new Post(content, user);
    }

    public void addComment(Post post, User user, String content) {
        Comment comment = new Comment(content, user);
        post.addComment(comment);
    }
}