public class PalindromeString {
    public static void main(String[] args) {
        String originalStr = "madam";
        // Convert to lowercase to ensure case-insensitive comparison (e.g., "Madam" is a palindrome)
        originalStr = originalStr.toLowerCase(); 
        
        StringBuilder reversedStrBuilder = new StringBuilder(originalStr);
        reversedStrBuilder.reverse();
        String reversedStr = reversedStrBuilder.toString();
        
        if (originalStr.equals(reversedStr)) {
            System.out.println(originalStr + " is a palindrome string.");
        } else {
            System.out.println(originalStr + " is not a palindrome string.");
        }
    }
}
