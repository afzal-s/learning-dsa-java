public class ReverseStringOrArray {

    public static void main(String[] args) {

        String str = "hello";
        reverseString(str.toCharArray());
    }

    public static void reverseString(char[] ch) {

        int left = 0;
        int right = ch.length - 1;

        while (left < right) {

            char temp = ch[left];
            ch[left] = ch[right];
            ch[right] = temp;

            left++;
            right--;
        }

        System.out.println(ch);
    }
}