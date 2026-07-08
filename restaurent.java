import java.util.*;
public class restaurent{
    public static void main(String[] args){
        Scanner in = new Scanner(System.in);
        int n = in.nextInt();
        HashMap<Integer,Integer> hm = new HashMap<>();
       
        for(int i = 0; i < n; i++){
            int num = in.nextInt();

            if(hm.containsKey(num)){
                hm.put(num,hm.get(num)+1);
            }
            else{
                hm.put(num,1);
            }
            
            }
        ArrayList<Integer> list = new ArrayList<>(hm.values());
        int total =0;
        for(int i=0;i<list.size();i++){
            if(list.get(i)>total*2){
                total+=list.get(i);
            }
        }
        Collections.sort(list);
        System.out.println(hm);
        System.out.println(list);

        System.out.println("total = "+total);

       
        
    }
}