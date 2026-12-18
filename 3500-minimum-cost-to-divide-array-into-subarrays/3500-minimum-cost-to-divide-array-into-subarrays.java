
class Solution {
    public long minimumCost(int[] nums, int[] cost, int k) {
        int n = nums.length;
        long[] p = pre(nums), c = pre(cost), dp = new long[n + 1];
        Arrays.fill(dp, Long.MAX_VALUE);
        dp[0] = 0;
        for (int r = 1; r <= n; r++)
        for (int l = 0; l < r; l++)
        dp[r] = Math.min(dp[r], dp[l] + p[r] * (c[r] - c[l]) + (long) k * (c[n] - c[l]));
        return dp[n];
    }

    long[] pre(int[] a) {
        long[] s = new long[a.length + 1];
        for (int i = 0; i < a.length; i++) s[i + 1] = s[i] + a[i];
        return s;
    }
}