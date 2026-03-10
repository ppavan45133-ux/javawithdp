public class DpTabulation {
    static int[] fib = new int[8];
    static int fibD(int n) {
        fib[0] = 0;
        fib[1] = 1;
        for (int i = 2; i <= n; i++) {
            fib[i] = fib[i - 1] + fib[i - 2];  // corrected
        }
        return fib[n];
    }
    static int fibD1(int n) {
        fib[0] = 0;
        fib[1] = 1;
        fib[2] = 1;
        for (int i = 2; i <= n; i++) {
            fib[i] = fib[i - 1] + fib[i - 2]+fib[i - 3];  // corrected
        }
        return fib[n];
    }

    public static void main(String[] args) {
        int ans = fibD(6);
        int ans1 =fibD1(6);
        System.out.println(ans);
         System.out.println(ans1);
    }
}