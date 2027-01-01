/**
 * Problem: 152. Maximum Product Subarray
 *
 * Given an integer array nums, find a contiguous subarray
 * that has the largest product and return its product.
 *
 * Example 1:
 * Input: nums = [2, 3, -2, 4]
 * Output: 6
 * Explanation:
 * The subarray [2, 3] has the maximum product of 6.
 *
 * Example 2:
 * Input: nums = [-2, 0, -1]
 * Output: 0
 * Explanation:
 * The result cannot be 2 because [-2, -1]
 * is not a contiguous subarray.
 *
 * Constraints:
 * 1 <= nums.length <= 2 * 10^4
 * -10 <= nums[i] <= 10
 * The product of any subarray fits in a 32-bit integer.
 *
 * Platform: LeetCode
 * Difficulty: Medium
 * Topic: Arrays
 * Problem Link: https://leetcode.com/problems/maximum-product-subarray/
 *
 * Brute Force Approach:
 * Generate all possible subarrays and calculate their products.
 * Time Complexity: O(n^3)
 * Space Complexity: O(1)
 *
 * Better Approach:
 * Use two nested loops and maintain a running product.
 * Time Complexity: O(n^2)
 * Space Complexity: O(1)
 *
 * Optimal Approach:
 * Algorithm: Prefix and Suffix Product
 *
 * Intuition:
 * 1. If all elements are positive, the entire array
 *    gives the maximum product.
 *
 * 2. If there are an even number of negative elements
 *    and no zeros, their product becomes positive.
 *
 * 3. If there are an odd number of negative elements,
 *    we may need to exclude the prefix up to the first
 *    negative element or the suffix from the last
 *    negative element.
 *
 * 4. If we encounter zero, reset the running product
 *    to 1 before processing the next element.
 *
 * 5. Traverse the array from both directions and
 *    maintain the maximum product encountered.
 *
 * Time Complexity: O(n)
 * Space Complexity: O(1)
 */

public class MaximumProductSubarray {

    public int maxProduct(int[] nums) {

        int prefix = 1;
        int suffix = 1;

        int n = nums.length;
        int res = Integer.MIN_VALUE;

        for (int i = 0; i < n; i++) {

            // Reset the prefix product after encountering zero
            if (prefix == 0) {
                prefix = 1;
            }

            // Reset the suffix product after encountering zero
            if (suffix == 0) {
                suffix = 1;
            }

            // Calculate product from left to right
            prefix = prefix * nums[i];

            // Calculate product from right to left
            suffix = suffix * nums[n - i - 1];

            // Update the maximum product
            res = Math.max(res, Math.max(suffix, prefix));
        }

        return res;
    }
}