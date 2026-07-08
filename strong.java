import java.util.*;

public class strong {
    public static void main(String[] args){
        System.out.println("enter the no:");
        Scanner sc=new Scanner(System.in);
        int a=sc.nextInt();
        int sum =0;

        while (a>0) {
            int fact =1;
            int digit=a%10;
            for(int i=1; i<=digit;i++){
                 fact=fact*i;
            }
            a=a/10;
            sum = sum+fact;
            
        }
        System.out.println(sum);
        

    }
    

}
