import java.util.Arrays;

public class P11_StrategyPatternSorting {
    interface SortStrategy {
        void sort(int[] arr);
    }

    static class BubbleSort implements SortStrategy {
        @Override
        public void sort(int[] arr) {
            for (int i = 0; i < arr.length - 1; i++) {
                for (int j = 0; j < arr.length - 1 - i; j++) {
                    if (arr[j] > arr[j + 1]) {
                        int t = arr[j];
                        arr[j] = arr[j + 1];
                        arr[j + 1] = t;
                    }
                }
            }
        }
    }

    static class SelectionSort implements SortStrategy {
        @Override
        public void sort(int[] arr) {
            for (int i = 0; i < arr.length - 1; i++) {
                int minIdx = i;
                for (int j = i + 1; j < arr.length; j++) {
                    if (arr[j] < arr[minIdx]) {
                        minIdx = j;
                    }
                }
                int t = arr[i];
                arr[i] = arr[minIdx];
                arr[minIdx] = t;
            }
        }
    }

    static class Sorter {
        private SortStrategy strategy;

        Sorter(SortStrategy strategy) {
            this.strategy = strategy;
        }

        void setStrategy(SortStrategy strategy) {
            this.strategy = strategy;
        }

        void execute(int[] arr) {
            strategy.sort(arr);
        }
    }

    public static void main(String[] args) {
        int[] a = {5, 1, 4, 2, 8};
        Sorter sorter = new Sorter(new BubbleSort());
        sorter.execute(a);
        System.out.println("BubbleSort: " + Arrays.toString(a));

        int[] b = {9, 3, 7, 1, 6};
        sorter.setStrategy(new SelectionSort());
        sorter.execute(b);
        System.out.println("SelectionSort: " + Arrays.toString(b));
    }
}
