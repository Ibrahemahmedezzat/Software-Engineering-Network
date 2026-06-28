import java.util.ArrayList;

public class Post {
    private String content;
    private User user;
    private ArrayList<Comment> comments;

    public Post(String content, User user) {
        this.content = content;
        this.user = user;
        this.comments = new ArrayList<>();
    }

    public void addComment(Comment comment) {
        comments.add(comment);
    }

    public String getContent() {
        return content;
    }

    public User getUser() {
        return user;
    }

    public ArrayList<Comment> getComments() {
        return comments;
    }
}