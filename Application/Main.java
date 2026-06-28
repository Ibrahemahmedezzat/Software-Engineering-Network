import java.util.ArrayList;

public class Main {
    public static void main(String[] args) {
        Sorter sorter = new Sorter();
        int [] vec = {5,2,3,4,1};
        sorter.setStrategy(new BubbleSort());
        sorter.sort(vec);
        for(int i = 0;i < vec.length;i++)
            System.out.println(vec[i]);
    }
}
