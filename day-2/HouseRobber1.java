public class HouseRobber1{
    public int rob(int[] nums) {
        if(nums.length==1)return nums[0];
        if(nums.length==2)return Math.max(nums[0],nums[1]);
        int[] dp=new int[nums.length];
        dp[0]=nums[0];
        dp[1]=Math.max(nums[0],nums[1]);
        for(int i=2;i<nums.length;i++){
            dp[i]=Math.max(nums[i]+dp[i-2],dp[i-1]);
        }
        return dp[nums.length-1];
    }

    public static void main(String[] args) {
        HouseRobber1 obj = new HouseRobber1();

        int[] nums = {2, 7, 9, 3, 1}; // example input
        int result = obj.rob(nums);

        System.out.println("Maximum amount that can be robbed: " + result);
    }
}
//https://leetcode.com/problems/house-robber/submissions/1939454769/
