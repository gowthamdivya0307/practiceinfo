import java.util.*;

public class bf {
    static long come(long a){
        a++;
        if(a%10==0 &&a>0){
            a=a/10;
        }
        return a;
    }
    public static void main(String[]args){
        Scanner in=new Scanner(System.in);
        long a=in.nextInt();
        HashSet<Long> seen=new HashSet<>();
        while(!seen.contains(a)){
            seen.add(a);
            a= come(a);
        }
        System.out.println(seen.size());
    }
    
}
