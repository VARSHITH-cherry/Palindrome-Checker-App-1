import java.util.Scanner;

public class UC4_TwoPointer {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter string: ");
        String input = sc.nextLine();

        char[] arr = input.toCharArray();
        int left = 0;
        int right = arr.length - 1;
        boolean palindrome = true;

        while (left < right) {
            if (arr[left] != arr[right]) {
                palindrome = false;
                break;
            }
            left++;
            right--;
        }

        System.out.println(palindrome ? "Palindrome" : "Not Palindrome");

        sc.close();
    }
}

