public class RemoveDuplicatesFromSortedArray {

    public static void main(String[] args) {

        int[] arr = {11, 11, 12, 12, 13};
        int res = containsDuplicate(arr);
        System.out.println(res);
    }

    public static int containsDuplicate(int[] arr) {

        if (arr.length == 0) return 0;

        int slow = 0; // 2nd time slow is 1

        for (int fast = 1; fast < arr.length; fast++) { // fast[1] = 11 second one // fast[2]

        // arr[fast] = s11 != arr[slow] = f11 but it is equal 
        // arr[fast] = 12 != arr[slow] = s11 -> it is not equal

            if(arr[fast] != arr[slow]) { 
                slow++;
                arr[slow] = arr[fast];
            }
        }

        return slow + 1;
    }
}