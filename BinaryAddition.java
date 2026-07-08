import java.util.Scanner;

public class BinaryAddition {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter first binary number: ");
        String b1 = sc.next();
        System.out.print("Enter second binary number: ");
        String b2 = sc.next();

        StringBuilder result = new StringBuilder();
        int i = b1.length() - 1; // Pointer for end of first string
        int j = b2.length() - 1; // Pointer for end of second string
        int carry = 0;

        // Loop as long as there are digits to add or a carry remaining
        while (i >= 0 || j >= 0 || carry > 0) {
            int sum = carry; // Start with the carry from the previous step

            if (i >= 0) {
                sum += b1.charAt(i) - '0'; // Convert char '0' or '1' to int 0 or 1
                i--;
            }
            if (j >= 0) {
                sum += b2.charAt(j) - '0';
                j--;
            }

            // sum can be 0, 1, 2, or 3 (if carry=1 and both digits=1)
            result.append(sum % 2); // The digit to keep (0 or 1)
            carry = sum / 2;        // The new carry (1 if sum >= 2)
        }

        // The result is built backwards, so we reverse it
        System.out.println("Sum: " + result.reverse().toString());
    }
}
