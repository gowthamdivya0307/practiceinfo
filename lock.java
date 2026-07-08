import java.util.*;

public class lock {


    public static void key(int n,int[] arr){
        ArrayList<Integer> err=new ArrayList<>();
        for(int i=0;i<n;i++){
            for(int j=1;j<n;j++){
                if(arr[i]>arr[j]){
                    err.add(Math.abs(arr[j]-arr[i]));
                }
                else{
                    err.add(Math.abs(arr[i]-arr[j]));
                }
            }
            
        }Collections.sort(err);
        
        for(int i =0;i<err.size();i++){

            if(err.get(i)%2==0&&err.get(i)!=0){
                System.out.println(err.get(i));
                break;
            }
        }



    }
    public static void main(String[] args){
        Scanner in =new Scanner(System.in);
        int n=in.nextInt();
        int [] arr=new int[n];
        for(int i=0;i<n;i++){
            arr[i]=in.nextInt();

        }
        key(n,arr);
        in.close();
    }
    
    
}
