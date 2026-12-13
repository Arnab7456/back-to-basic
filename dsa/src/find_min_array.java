import java.util.Arrays;

public class find_min_array {
    public static void main(String[] args) {
        int arr [] = {2,3,4,-1,-2,4,6,7};
//            int ans = minArray_1(arr);
//            System.out.println(ans);
        int ans = minArray_3(arr);
        System.out.println(ans);
        int ans1 = maxArray_1(arr);
        System.out.println(ans1);
    }
//    the best case no approach because -2 , i dont need to handel
    public static  int minArray_1(int [] arr){
        Arrays.sort(arr);
        return arr[0];
    }
//    not a optimal
    public static  int minArray_2(int [] arr){
        Arrays.sort(arr);
        for (int i = 0; i < arr.length; i++) {
            if (arr[i]>0){
                return arr[i];
            }
        }
        return -1;
    }
//    better way
    public static int minArray_3(int [] arr){
        int min = Integer.MAX_VALUE;
        for( int num : arr){
            if (num > 0  && num <min){
                min = num;
            }
        }
        return min;
    }
//    optimal way
    public static int maxArray_1(int [] arr){
        int max = Integer.MIN_VALUE;
        for( int num : arr){
            if (num > 0  && num >max){
                max= num;
            }
        }
        return max;
    }
}
