/**
 * Problem: 169. Majority Element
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