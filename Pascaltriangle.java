

public class Pascaltriangle {
    static void printPascal(int n) {
        for (int row = 1; row <= n; row++) {
      
            // nC0 = 1
            int c = 1;
            String line = "";
            for (int i = 1; i <= row; i++) {

                // The first value in a row is always 1
                line += c + " ";
                c = c * (row - i) / i;
            }
            System.out.println(line);
        }
    }


    public static void main(String[] args) {
        int n = 8;
        printPascal(n);
    }
}