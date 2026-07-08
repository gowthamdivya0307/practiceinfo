import java.util.*;

public class fre {
    public static void main(String[] agrs){
        Scanner sc=new Scanner(System.in);
        System.out.println("enter the string");
        String a=sc.nextLine();
        int len=a.length();
        int sum=0;
        char[] ca = a.toCharArray();
        HashMap<Character,Integer> hm = new HashMap<>();
        for(int i=0;i<a.length()-1;i++){
            if(hm.containsKey(ca[i])) {
                hm.put(ca[i], hm.get(ca[i]) + 1);
            } else {
                hm.put(ca[i], 1);
            }
        }
        System.out.println(hm);
    }
    
}
