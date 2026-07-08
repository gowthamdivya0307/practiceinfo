import java.util.*;

public class GDC {
    static int findgcd(int a,int b){
        while (b!=0) {
            int temp=b;
            b=a%b;
            a=temp;
            
        }
        return a;
    }
    public static void main (String [] args){
        System.out.println("enter the value A & B:");
        Scanner sc=new Scanner(System.in);
        int a=sc.nextInt();
        int b=sc.nextInt();
        System.out.println(findgcd(a, b));

    }
}
