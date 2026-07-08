import java.util.*;

public class Main {
   
    public static void main(String[] args){
         Scanner in =new Scanner(System.in);
        
        System.out.println("enter the array size :");
        int n=in.nextInt();
        System.out.println();
        int[] arr=new int[n];
        for(int i =0;i<n;i++){
            arr[i]=in.nextInt();
        }
        System.out.print("[");
        for(int i=0;i<n;i++){
            System.out.print(arr[i]+ " ");
            
        }
        System.out.println("]");
        int choose;

        do{
        System.out.println("1.selectionsort  || 2.insertionsort || 3.bubblesort ||. 4.mergesort || 6.insertvalue  || 7.delatevalus");
        choose=in.nextInt();
        switch(choose){

            case 1:
                selectiosort(n,arr);
                break;
            case 2:
                insertionsort(n,arr);
                break;
            case 3:
                bubblesort(n,arr);
                break;
            case 4:
                mergesort(n,arr);
                break;

            case 6:
                insertvalue(n,arr);
                break;
            case 7:
                delatevalu(n,arr);
                break;
            default:
                System.out.println("enter the coose");
                break;

        }
        }while(choose!=4);
    }





    public static void selectiosort(int n,int [] arr){

    

        for(int a=0;a<n;a++){
            int min=a;
            for(int j=a+1;j<n;j++){
                if(arr[j]<arr[min]){
                    min=j;
                }
            }
            int temp=arr[min];
            arr[min]=arr[a];
            arr[a]=temp;
        }
        System.out.println();
        System.out.print("[");
        for(int i=0;i<n;i++){
            System.out.print(arr[i] + " ");

        }
         System.out.print("]");
        
    }





    public static void insertionsort(int n,int[] arr){
        for(int i=1;i<n;i++){
            int key=arr[i];
            int j=i-1;
            while(j>=0 && arr[j]>key){
                arr[j+1]=arr[j];
                j--;
            }
            arr[j+1]=key;

        }
        for(int i=0;i<n;i++){
            System.out.print(arr[i] + " ");
        }
        System.out.println();
    }





    public static void bubblesort(int n,int[] arr){
        for( int i=0;i<n-1;i++){
            for(int j=0;j<n-i-1;j++){
                if(arr[j]>arr[j+1]){
                    int temp=arr[j];
                    arr[j]=arr[j+1];
                    arr[j+1]=temp;
                }
            }
        }
        for(int i=0;i<n;i++){
            System.out.print(arr[i] +" ");
        }
        System.out.println();
    }



    public static void mergesort(int n,int[] arr ){
        int mid=n/2;
        int i=0,j=mid+1,k=0;

        
        

         
         int[] newarr=new int[n];
         while(i<mid && j<n){
            if(arr[i] <=arr[j]){
                newarr[k]=arr[i];
                k++;
                i++;

            }
            else{
                newarr[k]=arr[j];
                k++;
                j++;
            }
         }
         while(i<mid){
            newarr[k]=arr[i];
            k++;
            i++;

         }
         while(j<n){
            newarr[k]=arr[j];
            k++;
            j++;
         }

         System.out.println(Arrays.toString(newarr));

    }






    public static void insertvalue(int n,int[] arr){

         Scanner in =new Scanner(System.in);
        System.out.println("enter the position;");
        int pos=in.nextInt();
        System.out.println("enter the value:");
        int value=in.nextInt();
        int[] newarr=new int[n+1];
        for(int i= 0;i<n+1;i++){
            if(i < pos-1){
                newarr[i]=arr[i];
            }
            else if(i==pos-1){
                newarr[i]=value;
            }
            else{
                newarr[i]=arr[i-1];
            }

            
        }
       
        for(int i=0;i<newarr.length;i++){
            System.out.print(newarr[i] + " ");
        }
        
    }




    public static void delatevalu(int n,int[] arr){
        Scanner in=new Scanner(System.in);
        System.out.print("enter the option to deleat: || 1.by valu || 2.by index");
        int data=in.nextInt();
        int [] newarr=new int[n-1];
            int j=0;
        if(data==1){
            System.out.println("enter the value;");
            int value= in.nextInt();
            boolean f=false;
            for(int x:arr){
                if(x == value){
                    f=true;
                    break;
                }
            }
            if(!f){
                System.out.println("no element present");
                for(int i=0;i<n;i++){
                    System.out.print(arr[i] + " ");
                }
            }
            else{
            for(int i=0;i<n;i++){
                if(arr[i]==value){
                    continue;

                }
                newarr[j]=arr[i];
                j++;
                
        
            }
            for(int i=0;i<newarr.length;i++){
            System.out.print(newarr[i]+ " ");
        }
    }
        System.out.println();

        }
        else if(data ==2){
            System.out.println("enter the position:");
            int pos=in.nextInt();
            if(pos<1 || pos>n){
            System.out.println("invalide");
        }
        else{
            
    
        for(int i=0;i<n;i++){
            if(i==pos-1){
                continue;
            }
            newarr[j]=arr[i];
            j++;
            
            
        }
        
        for(int i=0;i<newarr.length;i++){
            System.out.print(newarr[i]+ " ");
        }
        System.out.println();
        }
            

        }
        else{
            System.out.println("invalide");
            delatevalu(n,arr);
        }


        

    }

    
}


