import java.util.*;

public class MoveZeroesToEnd {

    public static void main(String[] args) {

        int[] nums = {0, 1, 0, 3, 12};
        int[] result = moveZeroesToEnd(nums);
        System.out.println(Arrays.toString(result));
    }

    public static int[] moveZeroesToEnd(int[] nums) {
        int count = 0;

        for(int num : nums) {
            if(num != 0) {
                nums[count] = num;
                count++;
            }
        }

        while(count < nums.length) {
            nums[count] = 0;
            count++;
        }

        return nums;
    }
}