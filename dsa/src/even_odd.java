public class even_odd {
    public static void main(String[] args) {
        int[] arr = {10, 5, 3, 2, 4};
        even_odd(arr);
    }

    public static void even_odd(int[] arr) {
        for (int i = 0; i < arr.length; i++) {
            if (arr[i] % 2 != 0) {
                System.out.println(arr[i] + " is odd");
            } else {
                System.out.println(arr[i] + " is even");
            }
        }
    }
}