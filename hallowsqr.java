import java.util.*;
public class hallowsqr {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter the number: ");
        int n = sc.nextInt();
        for (int col = 0; col < n; col++) {
            for (int row = 0; row < n; row++) {
                if (col == 0 || row == 0 || col == n - 1 || row == n - 1) {
                    System.out.print("* ");
                } else {
                    System.out.print("  ");
                }
            }
            System.out.println();
        }
    }
}
