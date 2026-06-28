import java.io.*;
import java.util.*;

public abstract class FileHandler {
    protected SortStrategy strategy;

    public void setStrategy(SortStrategy strategy) {
        this.strategy = strategy;
    }

    public final void processFile(String filename) {
        int[] data = readFile(filename);
        if (strategy != null && data.length > 0) {
            strategy.sort(data);
            writeFile(filename, data);
            System.out.println("Success: File " + filename + " sorted.");
        }
    }

    private int[] readFile(String filename) {
        List<Integer> list = new ArrayList<>();
        try (Scanner sc = new Scanner(new File(filename))) {
            while (sc.hasNextInt()) list.add(sc.nextInt());
        } catch (Exception e) {
            System.err.println("Error reading file: " + filename);
        }
        return list.stream().mapToInt(i -> i).toArray();
    }

    private void writeFile(String filename, int[] arr) {
        try (PrintWriter pw = new PrintWriter(new FileWriter(filename))) {
            for (int x : arr) pw.print(x + " ");
            pw.flush();
        } catch (Exception e) { e.printStackTrace(); }
    }
}