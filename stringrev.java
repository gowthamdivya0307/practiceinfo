import java.util.Scanner;

public class stringrev {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter the String: ");
        String s = sc.nextLine();
        int len = s.length();

        if(len%2==0){
            String s1 = s.substring(0,len/2);
            String s2 = s.substring(len/2,len);
            StringBuilder sb1 = new StringBuilder(s1).reverse();
            StringBuilder sb2 = new StringBuilder(s2).reverse();
        
            System.out.print(sb1.toString()+sb2.toString());
            
        }
        else{
            String mid = s.substring(len/2,len/2+1);
            String s1 = s.substring(0,len/2);
            String s2 = s.substring(len/2+1,len);

            StringBuilder sb1 = new StringBuilder(s1).reverse();
            StringBuilder sb2 = new StringBuilder(s2).reverse();
            
            System.out.print(sb1.toString()+mid+sb2.toString());
            
        }
    }

}
