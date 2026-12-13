import java.util.Arrays;

public class Reverse_array2 {
    public static void main(String[] args) {
        int arr [] = {1, 3, 3, 3, 5};
        revArray_2(arr);
        System.out.println(Arrays.toString(arr));
    }

        public static int[] revArray_2(int[] nums) {
            revHelper(nums, 0, nums.length - 1);
            return nums;
        }

        private static void revHelper(int[] arr, int start, int end) {
            if (start >= end) {
                return;
            }
            int temp = arr[start];
            arr[start] = arr[end];
            arr[end] = temp;
            revHelper(arr, start + 1, end - 1);
        }
    }

