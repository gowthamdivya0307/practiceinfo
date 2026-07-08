import java.util.*;

public class binary {
    public static void main(String[]args){
        System.out.println("enter the no:");
        Scanner sc=new  Scanner(System.in);
        long a=sc.nextLong();
        Stack<Long> s = new Stack<>();
        System.out.println(a);
        while (a>0) {
            long rem = a%2;
            s.push(rem);
            a=a/2; 
        }

        while(!s.isEmpty()){
            System.out.print(s.pop());
        }

    }
}
