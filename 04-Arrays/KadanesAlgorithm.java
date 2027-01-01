/**
 * Problem: 53. Maximum Subarray
 * Platform: LeetCode
 * Difficulty: Medium
 * Topic: Arrays, Dynamic Programming
 * Algorithm: Kadane's Algorithm

 *
 * Time Complexity: O(n)
 * Space Complexity: O(1)
 */

class KadanesAlgorithm {

    public int maxSubArray(int[] nums) {

        int max = nums[0];
        int sum = nums[0];

        for (int i = 1; i < nums.length; i++) {

            int curr = sum + nums[i];

            sum = Math.max(nums[i], curr);

            max = Math.max(max, sum);
        }

        return max;
    }
}