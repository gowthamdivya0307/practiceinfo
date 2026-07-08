import java.util.*;
public class strongnum {
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter the number: ");
        int n = sc.nextInt();
        int temp =n;
        int sum =0;
        while(temp>0){
            int digit = temp%10;
            int fact = 1;

            while(digit>0){
                fact = fact*digit;
                digit--;
            }
            sum = sum+fact;
            temp = temp/10;
        }
        if(sum==n){
            System.out.println("Strong number");
        }else{
            System.out.println("Not a strong number");
        }
        

    }
}
