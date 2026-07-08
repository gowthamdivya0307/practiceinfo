import java.util.*;

public class arrayzerocount {
    public static void main(String[]args){
        Scanner in=new Scanner(System.in);
        System.out.println("enter the arr size:"); 
        int n=in.nextInt();
        int[] list=new int[n];
        for(int i=0;i<n;i++){
            list[i]=in.nextInt();
        }
        System.out.println(list);

        ArrayList<Integer> list1=new ArrayList<>();
        ArrayList<Integer> list2=new ArrayList<>();
        int count=0;

        for(int j=0;j<n;j++){
           

            if(list[j] == 0){
                list1.add(list[j]);
                count++;
            }
            else{
                list2.add(list[j]);
            }
        }  
        list2.addAll(list1); 
        
        System.out.println(list2);
        System.out.println(count);


    }
    
}
