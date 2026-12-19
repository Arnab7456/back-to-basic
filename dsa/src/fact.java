public class fact {
    public static void main(String[] args) {
//        System.out.println(fact(5));
        System.out.println(fibo(10));
    }

    public static int fact(int num) {
        if (num < 0) {
            return -1;
        }

        if (num == 0 || num == 1) {
            return 1;
        }

        return num * fact(num - 1);
    }

    public static int fibo(int num) {
        if (num < 0) {
            return -1;
        }

        if (num == 0 || num == 1) {
            return num;
        }

        return fibo(num - 1) + fibo(num - 2);
    }
}