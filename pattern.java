import java.util.*;

class pattern {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.println("Enter the number: ");
        int n = sc.nextInt();
        int temp = n;
        for (int row = 0; row < n; row++) {
            for (int col = 0; col < temp - 1; col++) {
                System.out.print(" ");
            }
            for (int col = temp - 1; col < n; col++) {
                System.out.print("* ");
            }
            temp--;
            System.out.println();
        }
        for (int row = 1; row < n; row++) {
            for (int col = 0; col < row; col++) {
                System.out.print(" ");
            }
            for (int col = row; col < n; col++) {
                System.out.print("* ");
            }
            System.out.println();
        }

    }
}
