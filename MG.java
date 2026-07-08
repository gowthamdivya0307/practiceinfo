import java.util.*;

public class MG
{
    static void DEC(int a){
        System.out.println(a-- + --a + a-- + --a);
    }
     
    static void INC(int a){
        System.out.println(a++ + ++a + a++ + ++a);
    }

    public static void main(String[] args){
        System.out.print("enter the no:");
        Scanner sc=new Scanner(System.in);
        int a=sc.nextInt();
        INC(a);
        DEC(a);
    }
}