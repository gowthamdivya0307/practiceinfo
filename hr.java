import java.util.*;

public class hr {
    public static void main(String[] agrs){
        Scanner sc=new Scanner(System.in);
        System.out.println("enter the string:");
        String a=sc.nextLine();
        int len =a.length();
        if(len % 2== 0){
            String n1=a.substring(0,len/2);
            String n2=a.substring(len/2,len);
            StringBuilder s1= new StringBuilder(n1).reverse();
            StringBuilder s2 = new StringBuilder(n2).reverse();
            String sb1 =s1.toString();
            String sb2 = s2.toString();

            System.out.print(sb1+sb2);



        }
        else{
            String n1=a.substring(0,len/2);
            String mid=a.substring(len/2,(len/2)+1);
            String n2=a.substring((len/2)+1,len);
            StringBuilder s1= new StringBuilder(n1).reverse();
            StringBuilder s2 = new StringBuilder(n2).reverse();
            String sb1 =s1.toString();
            String sb2 = s2.toString();
            System.out.print(sb1+mid+sb2);
            
        }
         

    }
    
}
