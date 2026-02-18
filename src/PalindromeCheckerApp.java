/*public class PalindromeCheckerApp {
    public static void main(String[] args){
        System.out.println("Welcome to the palindrome Checker Management System");
        System.out.println("Version : 1.0");
        System.out.println("System initialized successfully");
    }
}

public class PalindromeCheckerApp {

    public static void main(String[] args) {

        String word = "madam";
        if (isPalindrome(word)) {
            System.out.println(word + " is a palindrome.");
        } else {
            System.out.println(word + " is not a palindrome.");
        }
    }

    public static boolean isPalindrome(String str) {
        int left = 0;
        int right = str.length() - 1;
        while (left < right) {
            if (str.charAt(left) != str.charAt(right)) {
                return false;
            }
            left++;
            right--;
        }
        return true;
    }
}*/

public class PalindromeCheckerApp {

    public static void main(String[] args) {
        String word = "level";

        String reversed = "";
        for (int i = word.length() - 1; i >= 0; i--) {
            reversed = reversed + word.charAt(i);
        }
        if (word.equals(reversed)) {
            System.out.println(word + " is a palindrome.");
        } else {
            System.out.println(word + " is not a palindrome.");
        }
    }
}



