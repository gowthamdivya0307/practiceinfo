import java.util.*;

public class HeroVillain {
    public static void main(String[] args) {
        Scanner in = new Scanner(System.in);

        if (!in.hasNextInt()) return;
        int N = in.nextInt();
        int M = in.nextInt();
        int H = in.nextInt();
        int[] villains = new int[N];
        for (int i = 0; i < N; i++) {
            villains[i] = in.nextInt();
        }

        // We try removing 'i' villains from the front
        for (int i = 0; i < N; i++) {
            if (canWin(villains, i, M, H)) {
                System.out.println(i);
                return;
            }
        }
        // If no victory possible, all villains must be removed
        System.out.println(N);
    }

    public static boolean canWin(int[] villains, int startIdx, int m, int h) {
        int currentHeroHealth = h;
        int heroesLeft = m;
        
        for (int j = startIdx; j < villains.length; j++) {
            if (heroesLeft <= 0) return false;

            if (currentHeroHealth > villains[j]) {
                // Hero wins, loses some health
                currentHeroHealth -= villains[j];
            } else if (currentHeroHealth < villains[j]) {
                // Hero loses, villain health remains same
                // Next hero steps up to fight the SAME villain
                heroesLeft--;
                currentHeroHealth = h;
                j--; // Stay on the same villain for the next hero
            } else {
                // Both defeated
                heroesLeft--;
                currentHeroHealth = h;
            }
        }
        return heroesLeft >= 0;
    }
}