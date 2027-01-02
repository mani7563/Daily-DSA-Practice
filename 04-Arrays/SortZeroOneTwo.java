/**
 * Problem: 75. Sort Colors
 *
 * Given an integer array nums containing only 0s, 1s and 2s,
 * sort the array in place in ascending order without using
 * the library's sorting function.
 *
 * Example 1:
 * Input: nums = [1, 0, 2, 1, 0]
 * Output: [0, 0, 1, 1, 2]
 *
 * Example 2:
 * Input: nums = [2, 0, 2, 1, 1, 0]
 * Output: [0, 0, 1, 1, 2, 2]
 *
 * Constraints:

 * 1 <= nums.length <= 10 pw 5
 * nums consists of 0, 1 and 2 only.

 * Platform: LeetCode
 * Difficulty: Medium
 * Topic: Arrays, Two Pointers
 * Problem Link: https://leetcode.com/problems/sort-colors/
 *
 * Brute Force Approach:
 * Use Arrays.sort().
 * Time Complexity: O(n log n) - typical sorting complexity
 *
 * Better Approach:
 * Count the occurrences of 0s, 1s and 2s.
 * Overwrite the original array using their frequencies.
 * Time Complexity: O(n)
 * Space Complexity: O(1)
 * Requires two traversals.
 *
 * Optimal Approach:
 * Algorithm: Dutch National Flag Algorithm
 *
 * Maintain three pointers: low, mid and high.
 *
 * 1. If nums[mid] == 0:
 *    Swap low and mid, increment both pointers.
 *
 * 2. If nums[mid] == 1:
 *    Increment mid.
 *
 * 3. If nums[mid] == 2:
 *    Swap mid and high, decrement high.
 *    Do not increment mid because the swapped element
 *    has not yet been processed.
 *
 * Time Complexity: O(n)
 * Space Complexity: O(1)
 * Requires only one traversal.
 *

 */

import java.util.Arrays;

public class SortZeroOneTwo {

    // Better Approach: Counting
    public void sortUsingCounting(int[] nums) {

        int zeros = 0;
        int ones = 0;
        int twos = 0;

        for (int i = 0; i < nums.length; i++) {

            if (nums[i] == 0) {
                zeros++;
            } else if (nums[i] == 1) {
                ones++;
            } else {
                twos++;
            }
        }

        int index = 0;

        while (zeros-- > 0) {
            nums[index++] = 0;
        }

        while (ones-- > 0) {
            nums[index++] = 1;
        }

        while (twos-- > 0) {
            nums[index++] = 2;
        }
    }

    // Optimal Approach: Dutch National Flag Algorithm
    public void sortZeroOneTwo(int[] nums) {

        int n = nums.length;

        int low = 0;
        int mid = 0;
        int high = n - 1;

        while (mid <= high) {

            if (nums[mid] == 0) {

                swap(nums, low, mid);
                low++;
                mid++;

            } else if (nums[mid] == 1) {

                mid++;

            } else if (nums[mid] == 2) {

                swap(nums, mid, high);
                high--;
            }
        }
    }

    private void swap(int[] arr, int left, int right) {

        int temp = arr[left];
        arr[left] = arr[right];
        arr[right] = temp;
    }

    public static void main(String[] args) {

        int[] arr1 = {1, 0, 2, 1, 0};
        int[] arr2 = arr1.clone();

        SortZeroOneTwo sorted = new SortZeroOneTwo();

        sorted.sortUsingCounting(arr1);
        sorted.sortZeroOneTwo(arr2);

        System.out.println("Counting Approach: "
                + Arrays.toString(arr1));

        System.out.println("Dutch National Flag: "
                + Arrays.toString(arr2));
    }
}