import java.util.ArrayList;




import java.util.*;

public class arry {
    public static void main(String[]args){
        Scanner in= new Scanner(System.in);
        ArrayList<Integer> arr1=new ArrayList<>();
        ArrayList<Integer> arr2=new ArrayList<>();
;
        System.out.println("enter the n1:");
        int n1=in.nextInt();
        
        for(int i=0;i<n1;i++){
            arr1.add(in.nextInt());


        }
        System.out.println("enter the n2:");
        int n2=in.nextInt();
        
        for(int j=0;j<n2;j++){
            arr2.add(in.nextInt());
            
        }
        arr1.addAll(arr2);
        Collections.sort(arr1);
       
        
        System.out.println(arr1);
          

        
      
                

        
    }
        

}
