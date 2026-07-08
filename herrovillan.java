import java.util.*;

public class herrovillan {
   
    public static void main(String[]args){
         Scanner in=new Scanner(System.in);
    
        int N=in.nextInt();
        int M=in.nextInt();
        int Hm=in.nextInt();
        int[] arr1=new int[N];
        int Hp=M*Hm;
        int Vp=0;
        int count=0;
        for(int i=0;i<N;i++){
             arr1[i]=in.nextInt();
             Vp+=arr1[i];
        }
        int []arr2=new int[M];
        for(int j=0;j<M;j++){
            arr2[j]=Hm;
        }

        System.out.println();
        System.out.println(M);
        System.out.println(N);
        System.out.println(Arrays.toString(arr1));
        System.out.println(Arrays.toString(arr2));
        System.out.println(Vp);
        System.out.println(Hp);
        if(Hp>=Vp){
            System.out.println(0);
        

    
    }
    else{
        while(Vp>Hp){
            System.out.println("element removed: "+ arr1[count]);
            Vp-=arr1[count];
            count++;
        }
        System.out.println(count);
        
    }
    
}
}
