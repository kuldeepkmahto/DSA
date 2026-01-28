package DSA;
public class SelectionSort{

    static void selection_Sort(int[] arr) {
        int n = arr.length;

        for (int i = 0; i < n - 1; i++) {
            int smallest = i;

            for (int j = i + 1; j < n; j++) {
                if (arr[smallest] > arr[j]) {
                    smallest = j;
                }
            }

            // swap
            int temp = arr[smallest];
            arr[smallest] = arr[i];
            arr[i] = temp;
        }
    }

    public static void main(String[] args) {
        int[] arr = {23, 4, 55, 0, 89, 9, 45, 90, 45};

        selection_Sort(arr);

        for (int i : arr) {
            System.out.print(i + " ");
        }
    }
}
