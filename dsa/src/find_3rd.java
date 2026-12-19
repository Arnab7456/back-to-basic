import java.util.Arrays;

public class find_3rd {
    public static void main(String[] args) {

        int [] arr = {10,5,2,6};
        int ans1 = find_3rd_largest(arr);
        System.out.println(ans1);
    }
    static int find_3rd_largest(int [] arr){
        int firstMax = Integer.MIN_VALUE;
        int secondMax = Integer.MIN_VALUE;
        int thirdMax = Integer.MIN_VALUE;

        for(int num : arr){
           if (num > firstMax){
               thirdMax = secondMax;
               secondMax = firstMax;
               firstMax = num;
           }
           else if (num > secondMax){
               thirdMax = secondMax;
               secondMax = num;
           }else if (num>thirdMax){
               thirdMax = num;
           }
        }
        return thirdMax;
    }
}
