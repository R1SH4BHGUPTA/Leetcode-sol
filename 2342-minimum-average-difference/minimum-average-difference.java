class Solution {
    public int minimumAverageDifference(int[] nums) {
        long total = 0, sum = 0;
        for (int num : nums) {
            total += num;
        }

        long min = Long.MAX_VALUE;
        int ans = 0;
        int n = nums.length;

        for (int i = 0; i < n; i++) {
            sum += nums[i];

            long left = sum / (i + 1);
            long right = (n - i - 1 == 0) ? 0 : (total - sum) / (n - i - 1);

            long diff = Math.abs(left - right);

            if (diff < min) {
                min = diff;
                ans = i;
            }
        }

        return ans;
    }
}