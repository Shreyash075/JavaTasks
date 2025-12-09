public class ReverseStringExample {

    public static void reverseString(String str) {
        System.out.println("String :" + str);
        String rev = "";
        for (int i = str.length() - 1; i >= 0; i--) {
            rev = rev + str.charAt(i);
        }
        System.out.println("The reversed form of '" + str + "' is '" + rev + "'.");
    }

    public static void main(String[] args) {
        reverseString("Hello");
    }
}
