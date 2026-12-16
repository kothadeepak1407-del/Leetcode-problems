class Solution {
    public int longestSubarray(int[] nums) {
        int n = nums.length;
        if (n <= 2) return n;

        int[] pref = new int[n];
        int[] suff = new int[n];

        // pref[i]: longest non-decreasing subarray ending at i
        pref[0] = 1;
        for (int i = 1; i < n; i++) {
            pref[i] = (nums[i] >= nums[i - 1]) ? pref[i - 1] + 1 : 1;
        }

        // suff[i]: longest non-decreasing subarray starting at i
        suff[n - 1] = 1;
        for (int i = n - 2; i >= 0; i--) {
            suff[i] = (nums[i] <= nums[i + 1]) ? suff[i + 1] + 1 : 1;
        }

        int ans = Math.max(1 + suff[1], pref[n - 2] + 1);

        for (int i = 1; i < n - 1; i++) {
            if (nums[i - 1] <= nums[i + 1]) {
                // Bridge left and right subarrays by replacing nums[i]
                ans = Math.max(ans, pref[i - 1] + 1 + suff[i + 1]);
            } else {
                // Extend either the left or the right subarray by 1
                ans = Math.max(ans, Math.max(pref[i - 1] + 1, 1 + suff[i + 1]));
            }
        }

        return ans;
    }
}