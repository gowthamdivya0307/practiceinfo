import java.util.*;
public class pascal{
    public static void main(String[]args){
        Scanner in=new Scanner(System.in);
        System .out.println("enter the no:");
        int n=in.nextInt();
        int[][] tri=new int[n][n];
        for(int i=0;i<n;i++){
            for(int s=0;s<n-i;s++){
                System.out.print(" ");
            }
        

            for(int j=0;j<=i;j++){
            if(j==0 || j==i){
                tri[i][j]=1;
            }
            else{
                tri[i][j]= tri[i-1][j-1]+tri[i-1][j];
            }
            System.out.print(tri[i][j] +" ");
        }
        System.out.println();
    }

    }
}