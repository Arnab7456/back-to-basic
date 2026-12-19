public class fibo {
    public static void main(String[] args) {
        System.out.println(fibo(5));
    }
    public static int fibo(int num){
        if(num < 0){
            return -1;
        }
        return (num-1) * (num-2);
    }
}
