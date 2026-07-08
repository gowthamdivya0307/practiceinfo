import java.util.*;

public class ret {
    public static void main(String[]args){
        Scanner in= new Scanner(System.in);
        int h=in.nextInt();
        int w=in.nextInt();
        int hi=in.nextInt();
        int wi=in.nextInt();
        
        int count=0;
        while(h>hi){
            if(h%2==0){
                h=h/2;
                count+=1;
            }
            else{
                h=(h+1)/2;
                count+=1;
            }
        }
        while(w>wi){
            if(w%2==0){
                w=w/2;
                count+=1;
            }
            else{
                w=(w+1)/2;
                count+=1;
            }
        }
        System.out.println(count);
        

    }
}
