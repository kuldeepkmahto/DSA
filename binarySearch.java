package DSA;
import java.util.*;

public class BinarySearch {

    static int Binary_Search(int[] arr, int target) {
        int left = 0;
        int right = arr.length - 1;

        while (left <= right) {
            int mid = left + (right - left) / 2; // time complexity is logn because search space is every time is halfed.

            if (arr[mid] == target) {
                return mid;
            } else if (arr[mid] > target) {
                right = mid - 1;
            } else {
                left = mid + 1;
            }
        }
        return -1;
    }

    public static void main(String[] args) {
        int[] arr = {12,23,34,56,78,89,90,100,109,456,890,1234};

        Scanner sc = new Scanner(System.in);
        int target = sc.nextInt();

        int find = Binary_Search(arr, target);
        System.out.println(find + " is the index");
    }
} 
