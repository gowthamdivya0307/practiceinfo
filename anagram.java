import java.util.*;

public class anagram {
    public static void main(String[]args){
        Scanner sc= new Scanner(System.in);
        System.out.println("enter the tow string");
        String a= sc.nextLine();
        String b= sc.nextLine();
        if(a.length()==b.length()){
         
            char[] arr1 = a.toLowerCase().toCharArray();
            char[] arr2 = b.toLowerCase().toCharArray();

            Arrays.sort(arr1);
            Arrays.sort(arr2);

            if(Arrays.equals(arr1, arr2)){
                System.out.print("Yes it is anagram");
            }
            else{
            System.out.print("Not an Anagram");
            }
            }

        
        else{
            System.out.print("Not an Anagram");
        }

    }

    
}
