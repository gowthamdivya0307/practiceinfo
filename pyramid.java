import java.util.*;

public class pyramid {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter the number: ");

        int n = sc.nextInt();

        for (int col = 0; col <=n; col++) {
            for (int row = 0; row < n - col; row++) {
                System.out.print(" ");
            }
            for (int row = n-col; row< n; row++) {
                System.out.print("* ");
            }
            System.out.println();
        }
        for (int col = 1; col <=n; col++) {
            for (int row = 0; row < col; row++) {
                System.out.print(" ");
            }
            for (int row = 0; row< n-col; row++) {
                System.out.print("* ");
            }
            System.out.println();
        }


    }
}
