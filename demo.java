import java.util.*;
class demo{
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter the number: ");
        int n = sc.nextInt();
        int temp = n;

        for(int row = 0;row<n;row++){


            for(int col=0;col<=temp-1;col++){
                System.out.print(" ");
            }

            for(int i =temp-1;i<n;i++){
                System.out.print(" * ");
            }


            for(int col=0;col<=row-1;col++){
                System.out.print(" * ");
            }
            
            System.out.println();
            temp--;
            
    }
    for(int row = 0;row<n+1;row++){


            for(int col=0;col<row;col++){
                System.out.print(" ");
            }

            for(int i =row;i<n;i++){
                System.out.print(" * ");
            }


            for(int col=row;col<=n;col++){
                System.out.print(" * ");
            }
            
            System.out.println();
            temp--;
            
    }
}
}