import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        FileHandler handler = new TextFileHandler();

        System.out.println("Enter filename (e.g., sorting.txt):");
        String filename = sc.nextLine();

       
        System.out.println("Choose Sorting Strategy:\n1- Bubble\n2- Selection\n3- Insertion\n4- Merge\n5- Quick");
        int choice = sc.nextInt();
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

        handler.processFile(filename);
    }
}