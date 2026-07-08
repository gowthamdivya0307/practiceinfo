import java.util.*;

public class foodtaste {

    static int max(int[] arr){
        int index=0,max=0;
     for(int i=0;i<arr.length;i++){
         if(max<arr[i]){
            max=arr[i];
            index=i;
            
         }
       
     }
     return index;
    }
    public static void main(String[]args){
        Scanner in =new Scanner(System.in);
        int n=in.nextInt();
        int m=in.nextInt();
        int result=0;int count=0;
        int[] arr1=new int[n];
        int[] arr2=new int[n];
        for(int i=0;i<n;i++){
            arr1[i]=in.nextInt();

        }
        System.out.println();
        for(int i=0;i<n;i++){
            arr2[i]=in.nextInt();
        }
        System.out.println(Arrays.toString(arr1));
        System.out.println(Arrays.toString(arr2));
         System.out.println();
        System.out.println("Solution part:");
         System.out.println();

        for(int i=0;i<m;i++){
            System.out.println(Arrays.toString(arr1));
            System.out.println();
             System.out.println("max element in this arr1 is "+arr1[max(arr1)]+" put this element is result = "+result+" + "+arr1[max(arr1)] +" = "+result);
             System.out.println();
            System.out.println("minus the max element "+arr1[max(arr1)]+" with D[i] = "+arr2[max(arr1)]+" and update the max element in the arr1");

            result +=arr1[max(arr1)];
            arr1[max(arr1)]-=arr2[max(arr1)];
            count++;
           
        }

        System.out.println("final output is "+result);
       
        System.out.println("count: "+count);


    }
    
}
