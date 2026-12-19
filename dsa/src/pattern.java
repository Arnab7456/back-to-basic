public class pattern {
    public static void main(String[] args) {
        pattern1(5);
        System.out.println("                   ");
        System.out.println("<==================>");
        pattern2(5);
        System.out.println("                   ");
        System.out.println("<==================>");
        pattern3(5);
        System.out.println("                   ");
        System.out.println("<==================>");
        pattern4(5);
        System.out.println("                   ");
        System.out.println("<==================>");
        pattern5(5);

        System.out.println("                   ");
        System.out.println("<==================>");
        pattern6(5);
        System.out.println("                   ");
        System.out.println("<==================>");
        pattern7(5);
        System.out.println("                   ");
        System.out.println("<==================>");
        pattern30(5);
    }

    static void pattern1(int n) {
        for (int row = 1; row <= n; row++) {
//            for every row , run the col
            for (int col = 1; col <= row; col++) {
                System.out.print("* ");
            }
            System.out.println();
        }
    }

    static void pattern2(int n) {
        for (int i = n; i >= 0; i--) {
            for (int col = 0; col <= i; col++) {
                System.out.print("* ");
            }
            System.out.println();
        }
    }

    static void pattern3(int n) {
        for (int row = 1; row <= n; row++) {
//            for every row , run the col
            for (int col = row; col <= n; col++) {
                System.out.print("* ");
            }
            System.out.println();
        }
    }

    static void pattern4(int n) {
        for (int row = 1; row <= n; row++) {
//            for every row , run the col
            for (int col = 1; col <= row; col++) {
                System.out.print(" " + col);
            }
            System.out.println();
        }
    }

    static void pattern5(int n) {
        for (int row = 1; row <= n; row++) {
//            for every row , run the col
            for (int col = 1; col <= n - row + 1; col++) {
                System.out.print(" " + col);
            }
            System.out.println();
        }
    }

    static void pattern6(int n) {

        // Increasing pattern
        for (int row = 1; row <= n; row++) {
            for (int col = 1; col <= row; col++) {
                System.out.print(col + " ");
            }
            System.out.println();
        }

        // Decreasing pattern
        for (int row = 2; row <= n; row++) {
            for (int col = 1; col <= n - row + 1; col++) {
                System.out.print(col + " ");
            }
            System.out.println();
        }
    }
    static void pattern7(int n) {

        // Increasing pattern
        for (int row = 1; row <= n; row++) {
            for (int col = 1; col <= row; col++) {
                System.out.print("* ");
            }
            System.out.println();
        }

        // Decreasing pattern
        for (int row = 2; row <= n; row++) {
            for (int col = 1; col <= n - row + 1; col++) {
                System.out.print("* ");
            }
            System.out.println();
        }
    }

    static void pattern30(int n) {

        for (int row = 1; row <= n; row++) {
            for (int spacr = 0; spacr < n - row; spacr++) {
                System.out.print(" ");
            }
//            for every row , run the col
            for (int col = row; col >= 1; col--) {
                System.out.print(col);
            }
            for (int col = 2; col <=row ; col++) {
                System.out.print(col);
            }
            System.out.println();
        }
    }

}