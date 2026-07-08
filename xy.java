import java.util.*;
public class xy {
    public static void main(String[]args){
        Scanner in=new Scanner(System.in);
        long n=in.nextInt();
        long temp=0;
        long sum=0;
        long i=1;
        boolean f=false;
        while(i*i<=n && !f){

        
        for(int j=1;j*j<n;j++){
            long a=i*i;
            long b=j*j;
            sum=a+b;
            if(sum<n){
                continue;
            }
            else if(sum==n){
                System.out.println(i+j);
                f=true;
                break;
            }
            else{
                System.out.println(-1);
                break;
            }
        }
        i++;

    }
  
        
              
                    
                
           
    }
    
}
