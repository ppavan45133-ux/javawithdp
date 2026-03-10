import java.util.Arrays;
public class DpMemoization {
    static int[] dp;
   static int fibD(int n){
        if(n==0)
            return 0;
        if(n==1)
            return 1;
        if(dp[n]!=-1)
            return dp[n];
        dp[n]=fibD(n-1)+fibD(n-2);
        return dp[n];
    }
    static int fibD1(int n){
        if(n==0)
            return 0;
        if(n==1||n==2)
            return 1;
        if(dp[n]!=-1)
            return dp[n];
        dp[n]=fibD1(n-1)+fibD1(n-2)+fibD1(n-3);
        return dp[n];
    }
    public static void main(String[] args) {
        dp=new int[8];
        Arrays.fill(dp, -1);
        int ans=fibD(6);
        int ans1=fibD1(6);
        System.out.println(ans);
        System.out.println(ans1);
    }
}
