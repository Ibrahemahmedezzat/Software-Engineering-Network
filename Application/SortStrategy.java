import java.util.ArrayList;

public interface SortStrategy {
    void sort(int [] data);
}

class BubbleSort implements SortStrategy{
    public void sort(int [] data){
        for(int i = 0;i < data.length - 1;i++){
            for(int j = 0;j < data.length - i - 1;j++){
                if(data[j] > data[j + 1]){
                    int temp = data[j];
                    data[j] = data[j + 1];
                    data[j + 1] = temp;
                }
            }
        }
    }
}
class MergeSort implements SortStrategy{
    public void sort(int [] data){
        // Merge Sort logic
    }
}
class Sorter {

    private SortStrategy Strategy;
    void setStrategy(SortStrategy Strategy){
        this.Strategy = Strategy;
    }
    void sort(int [] data){
        Strategy.sort(data);
    }
}
