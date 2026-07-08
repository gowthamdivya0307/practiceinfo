import java.util.*;

public class slop {

    public  static void  bridge(int n, int[]arr){
        for(int day=0;day<32;day++){
            long power=(long)Math.pow(2, day)-1;
            int faile=1;
            long preheight=arr[0];
            
            for(int i=1;i<n;i++){
                long  target=preheight-1;
                if(arr[i]>target){
                    long needtodig=arr[i]-target;
                    if(needtodig<=power){
                        preheight=arr[i];

                    }
                    else{
                        faile=0;

                    }
                }
                else{
                        preheight=arr[i];
                    }
                
            }
            if(faile==1){
                System.out.println(day);
                break;
            }
        }
      
    } 
    public static void main(String[]args){
        Scanner sc=new Scanner(System.in);
        int n=sc.nextInt();
        int[] arr=new int[n];
        for(int i= 0;i<n;i++){
            arr[i]=sc.nextInt();
        }
        System.out.println(n);
        System.out.println(Arrays.toString(arr));
        bridge(n,arr);


    }
    
}
