import java.util.Arrays;
import java.util.Collection;
import java.util.Collections;

public class Chocola {
    static int minCost(int[] horizontal, int[] vertical) {
        Arrays.sort(horizontal);
        Arrays.sort(vertical);
        int h = horizontal.length - 1, v = vertical.length - 1;
        int hp = 1, vp = 1;
        int cost = 0;
        while (h >= 0 && v >= 0) {
            if (horizontal[h] * vp > vertical[v] * hp) {
                cost += horizontal[h] * vp;
                hp++;
                h--;
            } else {
                cost += vertical[v] * hp;
                vp++;
                v--;
            }
        }
        while (h >= 0) {
            cost += horizontal[h] * vp;
            hp++;
            h--;
        }
        while (v >= 0) {
            cost += vertical[v] * hp;
            vp++;
            v--;
        }
        System.out.println("VP " + vp);
        System.out.println("HP " + hp);
        return cost;
    }

    public static void main(String[] args) {
        int[] hrz = { 4, 1, 2 };
        int[] vrt = { 2, 1, 3, 1, 4 };

        System.out.println("Cost of cutting chocolate into equal squares is: " + minCost(hrz, vrt));
    }
}
