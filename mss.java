import java.util.*;

public class mss{
    public static void swap( int n,int m,int[]arr) {
        long maxmss=Long.MIN_VALUE;
    
         
         for(int i=0;i<n;i++){
            for(int j=i;j<n;j++){
                ArrayList<Integer> list1=new ArrayList<>();
                ArrayList<Integer> list2=new ArrayList<>();
                for(int index=0;index<n;index++){
                    if(index>=i && index<=j){
                        list1.add(arr[index]);
                       
                        

                    }
                    else{
                        list2.add(arr[index]);
                    }
                }
                
               Collections.sort(list1);
               Collections.sort(list2,Collections.reverseOrder());
               long currentsum=0;
               for(int val:list1)currentsum+=val;
               int minswap=Math.min(m,Math.min(list1.size(),list2.size()));
               for(int k=0;k<minswap;k++){
                if(list1.get(k)<list2.get(k)){
                    currentsum=currentsum-list1.get(k)+list2.get(k);
                }
                else{
                    break;
                }
               }
               maxmss=Math.max(maxmss,currentsum);
              

            
                
            }
           
         } System.out.println(maxmss);


        
        

        
    }
    public static void main(String[] args){
        Scanner in=new Scanner(System.in);
        int n=in.nextInt();
        int m=in.nextInt();
        int[] arr=new int[n];
        for(int i=0;i<n;i++){
            arr[i]=in.nextInt();
        }
        System.out.println(m);
        System.out.println(Arrays.toString(arr));
        System.out.println();
        swap(n,m,arr);
           
}
}