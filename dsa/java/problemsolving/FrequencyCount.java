/*
    HashMap pattern: Frequency Count
    Problem: Count how many times each number appears.
    Example:
    nums = [1, 2, 1, 3, 2, 1]
    Frequency:
    1 -> 3 times
    2 -> 2 times
    3 -> 1 time
*/

import java.util.*;

public class FrequencyCount {

    public static void main(String[] args) {

        int[] nums = {1, 2, 1, 3, 2, 1};
        frequencyCount(nums);
    }

    public static void frequencyCount(int[] nums) {

        Map<Integer, Integer> freq = new HashMap<>();

        for(int num : nums) {

            freq.put(num, freq.getOrDefault(num, 0) + 1);
            /*
            if (freq.containsKey(num)) {
                int oldCount = freq.get(num);
                freq.put(num, oldCount + 1);
            } else {
                freq.put(num, 1);
            }
             */
        }

        System.out.println(freq);
    }
}