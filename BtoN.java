import java.util.*;
public class BtoN {
    public static void main(String[] args){
        System.out.println("enter the no:");
        Scanner sc=new  Scanner(System.in);
        long a=sc.nextLong();
        System.out.println(a);
        long power = 0;
        long sum =0;
        while (a>0) {
            long digit= a%10;
            if(digit==1){
                sum +=Math.pow(2, power);

            }
            power++;
            a=a/10;
        }

     System.out.println(sum);
    }
    
}
