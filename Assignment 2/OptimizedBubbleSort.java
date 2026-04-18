import java.util.Arrays;

public class OptimizedBubbleSort {

    public static void bubbleSort(int arr[]) {
        int n = arr.length;

        for (int i = 0; i < n - 1; i++) {

            boolean swapped = false; // flag

            for (int j = 0; j < n - i - 1; j++) {

                if (arr[j] > arr[j + 1]) {

                    // swap
                    int temp = arr[j];
                    arr[j] = arr[j + 1];
                    arr[j + 1] = temp;

                    swapped = true; // swap happened
                }
            }

            // 🔥 IMPORTANT: if no swap, array is already sorted
            if (swapped == false) {
                break;
            }
        }
    }

    public static void main(String[] args) {
        int arr[] = {1, 2, 3, 4};

        bubbleSort(arr);

        System.out.println(Arrays.toString(arr));
    }
}