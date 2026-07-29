import java.util.*;

public class SetContainsDuplicate {

    public static void main(String[] args) {

        int[] nums = {4, 9, 2, 4, 7};
        boolean duplicate = containsDuplicate(nums);
        System.out.println(duplicate);
    }

    public static boolean containsDuplicate(int[] nums) {

        Set<Integer> duplicate = new HashSet<>();

        for (int num: nums) {
            
            if(duplicate.contains(num)) {
                return true;
            }

            duplicate.add(num);
        }

        return false;
    }
}