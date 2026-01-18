package neetcode;

import java.util.HashMap;
import java.util.Map;

public class FindDuplicate {


    public static void main(String[] args) {
        FindDuplicate finder = new FindDuplicate();
        int[] nums = {2, 8, 7, 3, 2};
        System.out.println(finder.duplicateUsingMap(nums)); // Output: true
    }
    boolean duplicate(int[] nums) {
        for (int i = 0; i < nums.length; i++) {
            int index = Math.abs(nums[i]) - 1;
            if (nums[index] < 0) {
                return true;
            }
            nums[index] = -nums[index];
        }
        return false;
    }

    boolean duplicateUsingMap(int[] nums) {
        Map<Integer, Integer> map = new HashMap<>();
        for (int num : nums) {
            if (map.containsKey(num)) {
                return true;
            }
            map.put(num, 1);

        }
        return false;
    }
}
