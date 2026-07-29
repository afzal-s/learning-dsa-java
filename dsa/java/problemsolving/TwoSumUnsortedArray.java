// 1. Two Sum (Unsorted Array) → HashMap

import java.util.*;

public class TwoSumUnsortedArray {

    public static void main(String[] args) {

        // int[] nums = {2, 7, 11, 15};
        int[] nums = {3, 2, 4};
        int target = 6;

        int[] result = twoSum(nums, target);
        System.out.println(Arrays.toString(result));
    }

    public static int[] twoSum(int[] nums, int target) {

        Map<Integer, Integer> map = new HashMap<>();


        for(int i = 0; i < nums.length; i++) { // 2 -> 7 -> 11 -> 15
            
            int current = nums[i];
            int needed = target - current;
            
            if(map.containsKey(needed)) { // here we are checking if map contains 7?
                return new int[] {map.get(needed), i}; // if yes then we have 2 and map contains 7 so 2 + 7 = 9 -> return
            }

            map.put(current, i);
        }

        return new int[] {-1, -1};
    }
}

