/**
 * Problem: 53. Maximum Subarray
 * Given an integer array nums, find the subarray with the largest sum and return 
 * the sum of the elements present in that subarray.
 * A subarray is a contiguous non-empty sequence of elements within an array.

 * Example 1:
 * Input: nums = [2, 3, 5, -2, 7, -4]
 * Output: 15
 * Explanation:
 * The subarray from index 0 to index 4 has the largest sum = 15

 * Constraints:
 * 1 <= nums.length <= 10 pow 5
 * -10 pow 4 <= nums[i] <= 10 pow 4
 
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
