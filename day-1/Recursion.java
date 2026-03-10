public class Recursion {
    static int Fact(int n) {
        if (n == 0 || n == 1)
            return 1;
        return n * Fact(n - 1);
    }

    static int Fib(int n) {
        if (n == 0)
            return 0;
        if (n == 1)
            return 1;
        return Fib(n - 1) + Fib(n - 2);
    }

    static int Trib(int n) {
        if (n == 0)
            return 0;
        if (n == 1 || n == 2)
            return 1;
        return Trib(n - 1) + Trib(n - 2) + Trib(n - 3);
    }

    public static void main(String[] args) {
        int a = Fact(5);
        int b = Fib(6);
        int c = Trib(6);

        System.out.println("Factorial: " + a);
        System.out.println("Fibonacci: " + b);
        System.out.println("Tribonacci: " + c);
    }
}