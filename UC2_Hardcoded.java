public class UC2_Hardcoded {
    public static void main(String[] args) {
        String word = "madam";
        String reversed = new StringBuilder(word).reverse().toString();

        if (word.equals(reversed))
            System.out.println(word + " is a palindrome");
        else
            System.out.println(word + " is NOT a palindrome");
    }
}
