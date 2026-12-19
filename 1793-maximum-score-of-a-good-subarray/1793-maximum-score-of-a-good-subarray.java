class Solution {
    public int maximumScore(int[] nums, int k) {
        int n = nums.length;
        int left = k;
        int right = k;
        int minVal = nums[k];
        long maxScore = nums[k];

        while (left > 0 || right < n - 1) {
            if (left == 0) {
                right++;
            } else if (right == n - 1) {
                left--;
            } else if (nums[left - 1] > nums[right + 1]) {
                left--;
            } else {
                right++;
            }

            minVal = Math.min(minVal, Math.min(nums[left], nums[right]));
            long score = (long) minVal * (right - left + 1);
            if (score > maxScore) {
                maxScore = score;
            }
        }

        return (int) maxScore;
    }
}