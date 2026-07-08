import java.util.*;

public class Solution {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        
        // 1. Count how many dishes each type has
        Map<Integer, Integer> counts = new HashMap<>();
        for (int i = 0; i < n; i++) {
            int type = sc.nextInt();
            counts.put(type, counts.getOrDefault(type, 0) + 1);
        }

        // 2. Put all the quantities into a list and sort them
        List<Integer> qty = new ArrayList<>(counts.values());
        Collections.sort(qty);

        long maxTotal = 0;

        // 3. Try every quantity as a potential starting order
        for (int i = 0; i < qty.size(); i++) {
            // We can start with any amount from 1 up to qty[i]
            // We only really need to test starting with the FULL pile qty[i]
            // and maybe 1, but testing the full pile is most common for max
            for (int start = 1; start <= qty.get(i); start++) {
                long currentSum = start;
                int target = start * 2;
                
                // Track which piles we've already used
                boolean[] used = new boolean[qty.size()];
                used[i] = true;

                // 4. Try to keep doubling
                while (true) {
                    boolean found = false;
                    for (int j = 0; j < qty.size(); j++) {
                        if (!used[j] && qty.get(j) >= target) {
                            currentSum += target;
                            target *= 2;
                            used[j] = true;
                            found = true;
                            break;
                        }
                    }
                    if (!found) break;
                }
                maxTotal = Math.max(maxTotal, currentSum);
            }
        }
        System.out.println(maxTotal);
    }
}