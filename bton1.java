import java.math.BigInteger;
import java.util.*;

public class bton1 {
    public static void main(String[] args) {
        System.out.println("enter the no:");
        Scanner sc = new Scanner(System.in);
        
        // 1. Read the input
        BigInteger a = sc.nextBigInteger();
        System.out.println("Binary input: " + a);

        int power = 0;
        // 2. Use BigInteger for sum (because binary converts to huge decimals)
        BigInteger sum = BigInteger.ZERO; 

        // 3. Comparison: a > 0 becomes a.compareTo(BigInteger.ZERO) > 0
        while (a.compareTo(BigInteger.ZERO) > 0) {
            
            // 4. Modulo: a % 10 becomes a.remainder(BigInteger.TEN)
            BigInteger digit = a.remainder(BigInteger.TEN);

            // 5. Equality: digit == 1 becomes digit.equals(BigInteger.ONE)
            if (digit.equals(BigInteger.ONE)) {
                // Calculation: sum = sum + 2^power
                BigInteger two = BigInteger.valueOf(2);
                sum = sum.add(two.pow(power));
            }

            power++;
            
            // 6. Division: a = a / 10 becomes a.divide(BigInteger.TEN)
            a = a.divide(BigInteger.TEN);
        }

        System.out.println("Decimal Result: " + sum);
    }
}