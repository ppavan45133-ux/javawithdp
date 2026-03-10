public class Fibonnacci {

    static int fib(int n) {
        if (n <= 1)
            return n;
//https://leetcode.com/problems/fibonacci-number/submissions/1939341578/
        int a = 0, b = 1;

        for (int i = 2; i <= n; i++) {
            int c = a + b;
            a = b;
            b = c;
        }

        return b;
    }

    public static void main(String[] args) {
        int n = 4;
        System.out.println("Output: " + fib(n));
    }
}

