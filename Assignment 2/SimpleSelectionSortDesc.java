public class SimpleSelectionSortDesc {

    public static void main(String[] args) {

        int arr[] = {3, 5, 1, 2};

        for (int i = 0; i < arr.length; i++) {

            for (int j = i + 1; j < arr.length; j++) {

                // just swap if bigger element found
                if (arr[j] > arr[i]) {

                    int temp = arr[i];
                    arr[i] = arr[j];
                    arr[j] = temp;
                }
            }
        }

        // print result
        for (int num : arr) {
            System.out.print(num + " ");
        }
    }
}