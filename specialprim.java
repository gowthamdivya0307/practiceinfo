import java.util.*;

public class specialprim {
    public static void main(String[]args){
        Scanner in=new Scanner(System.in);
            int n=in.nextInt();
            int count=0;
            for(int i=0;i<=n;i++){
                for(int j=i;j<=n;j++){
                    int prim=i+j;
                    if(prim%2!=0){
                        count+=1;
                    }

                }

            }
            System.out.println(count);
        
    }
    
}
