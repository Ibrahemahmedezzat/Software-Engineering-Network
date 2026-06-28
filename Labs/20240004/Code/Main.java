import java.util.*;

public class Main {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.print("Enter file name: ");
        String file = sc.nextLine();

        System.out.println("Choose sorting algorithm:");
        System.out.println("1- BubbleSort");
        System.out.println("2- SelectionSort");
        System.out.println("3- InsertionSort");
        System.out.println("4- MergeSort");
        System.out.println("5- QuickSort");

        int choice = sc.nextInt();

        FileHandler handler = new FileHandler();

        switch (choice) {
            case 1 -> handler.setStrategy(new BubbleSort());
            case 2 -> handler.setStrategy(new SelectionSort());
            case 3 -> handler.setStrategy(new InsertionSort());
            case 4 -> handler.setStrategy(new MergeSort());
            case 5 -> handler.setStrategy(new QuickSort());
            default -> {
                System.out.println("Invalid choice");
                return;
            }
        }

        handler.processFile(file);
    }
}