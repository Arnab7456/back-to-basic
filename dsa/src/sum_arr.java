public class sum_arr {
    public static void main(String[] args) {
        int [] arr = {1,4,6,3,2};
        int ans = arr_sum(arr);
        System.out.println(ans);
    }
    public static int arr_sum(int [] arr){
        int sum = 0 ;
        for (int i = 0; i < arr.length; i++) {
            sum += arr[i];
        }
        return sum;
    }
}
