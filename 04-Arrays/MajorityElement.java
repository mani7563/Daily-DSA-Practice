/**
 * Problem: 169. Majority Element
 * Given an integer array nums of size n, return the majority element of the array.
 * The majority element of an array is an element that appears more than n/2 times in the array. 
 * The array is guaranteed to have a majority element.
 
 * Input: nums = [7, 0, 0, 1, 7, 7, 2, 7, 7]
 *  Output: 7
 *  The number 7 appears 5 times in the 9 sized array
 
 * Constraints:
 * n == nums.length.
 * 1 <= n <= 105
 * -10 pow 4 <= nums[i] <= 10 pow 4
 * One value appears more than n/2 times.

 * Platform: LeetCode
 * Difficulty: Easy
 * Topic: Arrays
 * Algorithm: Boyer-Moore Voting Algorithm

 *
 * Time Complexity: O(n)
 * Space Complexity: O(1)
 */

class MajorityElement {

    public int majorityElement(int[] nums) {

        int count = 1;
        int maj = nums[0];

        for (int i = 1; i < nums.length; i++) {

            if (nums[i] == maj) {
                count++;
            } else if (count == 0) {
                count = 1;
                maj = nums[i];
            } else {
                count--;
            }
        }

        return maj;
    }
}
