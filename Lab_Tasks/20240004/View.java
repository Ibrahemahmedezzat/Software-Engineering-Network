public class View {

    public void display(Post post) {
        System.out.println(post.getUser().getName() + " posted : " + post.getContent());
        System.out.println("number of comments : " + post.getComments().size());

        for (Comment c : post.getComments()) {
            System.out.println(c.getUser().getName() + " commented : " + c.getContent());
        }
    }
}