/**
 * Problem: 229. Majority Element II
 * Platform: LeetCode
 * Difficulty: Medium
 * Topic: Arrays
 * we can use HashMap but here we have to use extra space for using HashMap
 * Algorithm: Extended Boyer-Moore Voting Algorithm

 *
 * Time Complexity: O(n)
 * Space Complexity: O(1)
 */

import java.util.ArrayList;
import java.util.List;

public class MajorityElementII {

    public List<Integer> majorityElementTwo(int[] nums) {

        List<Integer> res = new ArrayList<>();

        int count1 = 0;
        int count2 = 0;

        int e1 = Integer.MIN_VALUE;
        int e2 = Integer.MIN_VALUE;

        // Phase 1: Identify potential candidates
        for (int i = 0; i < nums.length; i++) {

            if (count1 == 0 && e2 != nums[i]) {
                count1 = 1;
                e1 = nums[i];

            } else if (count2 == 0 && e1 != nums[i]) {
                count2 = 1;
                e2 = nums[i];

            } else if (nums[i] == e1) {
                count1++;

            } else if (nums[i] == e2) {
                count2++;

            } else {
                count1--;
                count2--;
            }
        }

        // Phase 2: Verify actual frequencies
        count1 = 0;
        count2 = 0;

        for (int i = 0; i < nums.length; i++) {

            if (nums[i] == e1) {
                count1++;
            }

            if (nums[i] == e2) {
                count2++;
            }
        }

        int maj = nums.length / 3 + 1;

        if (count1 >= maj) {
            res.add(e1);
        }

        if (count2 >= maj && e1 != e2) {
            res.add(e2);
        }

        return res;
    }
}