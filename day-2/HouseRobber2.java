public class HouseRobber2 {
    public int rob(int[] nums) {
        int n = nums.length;

        if (n == 1) return nums[0];

        return Math.max(robRange(nums, 0, n - 2), robRange(nums, 1, n - 1));
    }

    public int robRange(int[] nums, int start, int end) {
        if (start == end) return nums[start];

        int[] dp = new int[nums.length];

        dp[start] = nums[start];
        dp[start + 1] = Math.max(nums[start], nums[start + 1]);

        for (int i = start + 2; i <= end; i++) {
            dp[i] = Math.max(nums[i] + dp[i - 2], dp[i - 1]);
        }

        return dp[end];
    }

    public static void main(String[] args) {

        HouseRobber2 obj = new HouseRobber2();

        int[] nums = {2, 3, 2};   // example input

        int result = obj.rob(nums);

        System.out.println("Maximum money robbed: " + result);
    }
}