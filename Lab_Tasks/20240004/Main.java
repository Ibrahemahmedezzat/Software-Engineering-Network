public class Main {
    public static void main(String[] args) {

        Controller controller = new Controller();
        View view = new View();

        User hassan = new User("Hassan");
        User omar = new User("Omar");

        Post post = controller.createPost(hassan, "YOLO!");

        // Before Modification and adding the comment
        view.display(post);

        System.out.println("-----");

        // After Modification and adding the comment
        controller.addComment(post, omar, "wisdom :D");

        view.display(post);
    }
}