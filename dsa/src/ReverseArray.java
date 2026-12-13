import java.util.Arrays;

public class ReverseArray {

    public static void main(String[] args) {
        int arr[] = {1, 3, 3, 3, 5};
        rev(arr);
        System.out.println(Arrays.toString(arr));
    }
    public static void rev(int[] arr) {
        revHelper(arr, 0, arr.length - 1);
    }
    public static void revHelper(int[] arr, int start, int end) {
//        call stack 2>=2
        if (start >= end) {
            return;
        }
//        swap logic
        int temp = arr[start];
        arr[start] = arr[end];
        arr[end] = temp;

        revHelper(arr, start + 1, end - 1);
    }
}
