/**
 * Problem: 15. 3Sum
 *
 * Given an integer array nums, return all unique triplets
 * [nums[i], nums[j], nums[k]] such that:
 *
 * i != j, i != k, j != k
 * nums[i] + nums[j] + nums[k] == 0
 *
 * The result must not contain duplicate triplets.
 *
 * Example 1:
 * Input: nums = [-1, 0, 1, 2, -1, -4]
 * Output: [[-1, -1, 2], [-1, 0, 1]]
 *
 * Example 2:
 * Input: nums = [0, 1, 1]
 * Output: []
 *
 * Example 3:
 * Input: nums = [0, 0, 0]
 * Output: [[0, 0, 0]]
 *
 * Constraints:
 * 3 <= nums.length <= 3000
 * -10^5 <= nums[i] <= 10^5
 *
 * Platform: LeetCode
 * Difficulty: Medium
 * Topic: Arrays, Hashing, Sorting, Two Pointers
 * Problem Link: https://leetcode.com/problems/3sum/
 *
 * Approach 1: Brute Force
 * Generate all possible triplets using three nested loops.
 * Use a HashSet to eliminate duplicate triplets.
 *
 * Approach 2: Hashing
 * Fix one element and find the remaining two elements
 * using a HashSet.
 *
 * Approach 3: Sorting + Two Pointers + HashSet
 * Sort the array and use two pointers to find triplets.
 * Use a HashSet to eliminate duplicate triplets.
 *
 * Approach 4: Optimal - Sorting + Two Pointers
 * Sort the array, fix one element and use two pointers.
 * Skip duplicate elements instead of using a HashSet.
 *
 * Optimal Time Complexity: O(n^2)
 * Optimal Auxiliary Space Complexity: O(1)
 * Excluding output storage and sorting overhead.
 *
 * Challenge: Striver 45-Day Challenge
 * Date: 2027-01-02
 */

import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashSet;
import java.util.List;
import java.util.Set;

public class ThreeSum {

    // Approach 1: Brute Force
    // Time: O(n^3), Auxiliary Space: O(k)

    public List<List<Integer>> threeSumBruteForce(int[] nums) {

        int n = nums.length;

        Set<List<Integer>> set = new HashSet<>();

        Arrays.sort(nums);

        for (int i = 0; i < n - 2; i++) {

            for (int j = i + 1; j < n - 1; j++) {

                for (int k = j + 1; k < n; k++) {

                    if (nums[i] + nums[j] + nums[k] == 0) {

                        List<Integer> temp = new ArrayList<>();

                        temp.add(nums[i]);
                        temp.add(nums[j]);
                        temp.add(nums[k]);

                        set.add(temp);
                    }
                }
            }
        }

        return new ArrayList<>(set);
    }


    // Approach 2: Hashing
    // Expected Time: O(n^2), Auxiliary Space: O(n + k)

    public List<List<Integer>> threeSumUsingHashing(int[] nums) {

        int n = nums.length;

        Set<List<Integer>> set = new HashSet<>();

        Arrays.sort(nums);

        for (int i = 0; i < n - 2; i++) {

            Set<Integer> hashset = new HashSet<>();

            for (int j = i + 1; j < n; j++) {

                // a + b + c = 0
                // c = -(a + b)

                int temp = -(nums[i] + nums[j]);

                if (hashset.contains(temp)) {

                    List<Integer> list = new ArrayList<>();

                    list.add(nums[i]);
                    list.add(temp);
                    list.add(nums[j]);

                    set.add(list);
                }

                hashset.add(nums[j]);
            }
        }

        return new ArrayList<>(set);
    }


    // Approach 3: Two Pointers + HashSet
    // Expected Time: O(n^2), Auxiliary Space: O(k)

    public List<List<Integer>> threeSumUsingSet(int[] nums) {

        Arrays.sort(nums);

        int n = nums.length;

        Set<List<Integer>> set = new HashSet<>();

        for (int i = 0; i < n - 2; i++) {

            int left = i + 1;
            int right = n - 1;

            while (left < right) {

                int sum = nums[i] + nums[left] + nums[right];

                if (sum == 0) {

                    set.add(Arrays.asList(
                            nums[i], nums[left], nums[right]));

                    left++;
                    right--;

                } else if (sum < 0) {

                    left++;

                } else {

                    right--;
                }
            }
        }

        return new ArrayList<>(set);
    }


    // Approach 4: Optimal - Sorting + Two Pointers
    // Time: O(n^2), Auxiliary Space: O(1)

    public List<List<Integer>> threeSum(int[] nums) {

        Arrays.sort(nums);

        int n = nums.length;

        List<List<Integer>> res = new ArrayList<>();

        for (int i = 0; i < n - 2; i++) {

            // Skip duplicate fixed elements
            if (i > 0 && nums[i] == nums[i - 1]) {
                continue;
            }

            // No zero-sum triplet is possible beyond this point
            if (nums[i] > 0) {
                break;
            }

            int left = i + 1;
            int right = n - 1;

            while (left < right) {

                int sum = nums[i] + nums[left] + nums[right];

                if (sum == 0) {

                    List<Integer> list = new ArrayList<>();

                    list.add(nums[i]);
                    list.add(nums[left]);
                    list.add(nums[right]);

                    res.add(list);

                    left++;
                    right--;

                    // Skip duplicate right elements
                    while (left < right &&
                            nums[right] == nums[right + 1]) {

                        right--;
                    }

                    // Skip duplicate left elements
                    while (left < right &&
                            nums[left] == nums[left - 1]) {

                        left++;
                    }

                } else if (sum < 0) {

                    left++;

                } else {

                    right--;
                }
            }
        }

        return res;
    }


    public static void main(String[] args) {

        int[] arr = {2, -2, 0, 3, -3, 5};

        ThreeSum ts = new ThreeSum();

        System.out.println("Brute Force: "
                + ts.threeSumBruteForce(arr.clone()));

        System.out.println("Hashing: "
                + ts.threeSumUsingHashing(arr.clone()));

        System.out.println("Two Pointers + Set: "
                + ts.threeSumUsingSet(arr.clone()));

        System.out.println("Optimal Approach: "
                + ts.threeSum(arr.clone()));
    }
}