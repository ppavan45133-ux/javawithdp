public class ClimbingStairs {
    public int climbStairs(int n) {
        if (n <= 2)
            return n;
        //https://leetcode.com/problems/climbing-stairs/submissions/1939384638/

        int a = 1;
        int b = 2;

        for (int i = 3; i <= n; i++) {
            int c = a + b;
            a = b;
            b = c;
        }

        return b;
    }

    public static void main(String[] args) {
        int n = 3;
        ClimbingStairs obj = new ClimbingStairs();  
        System.out.println("Output: " + obj.climbStairs(n));
    }
}
