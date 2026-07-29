import java.util.Arrays;

public class ContainsDuplicate {

	public static void main(String[] args) {

		int[] arr = {1, 2, 3, 4, 1};
		boolean containsDuplicateResult = containsDuplicate(arr);
		System.out.println(containsDuplicateResult);
	}

	public static boolean containsDuplicate(int[] arr) {
		return Arrays.stream(arr).distinct().count() < arr.length;
	}
}