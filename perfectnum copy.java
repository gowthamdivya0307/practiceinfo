import java.util.*;
public class perfectnum {
    public static void main(String[]args){
        System.out.println("enetr the no:");
        Scanner sc=new Scanner(System.in);
        int a=sc.nextInt();
        int sum=0;
        for(int i=1;i<=a/2;i++)
        {
            if(a%i==0){
                sum+=i;

            }
        }
        if (a==sum){
            System.out.println("it is perfect no :" + sum);
        }
        else {
            System.out.println(" it is not perfect number :" + a);
        }


    }
    
}
