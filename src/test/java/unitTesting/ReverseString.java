package unitTesting;

public class ReverseString {
    public static void main(String[] args) {
        System.out.println(reverseString("cat"));

    }

    public static String reverseString(String str) {
        if (str == null) {
            return "";
        }
        StringBuilder reverse = new StringBuilder();
        for (int i = str.length() - 1; i >= 0; i--) {
            reverse.append(str.charAt(i));
        }
        return reverse.toString();
    }


}


