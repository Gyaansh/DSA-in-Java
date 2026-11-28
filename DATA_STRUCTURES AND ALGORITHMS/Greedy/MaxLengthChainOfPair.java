import java.util.Arrays;
import java.util.Comparator;

public class MaxLengthChainOfPair {
    // same as activity selection
    static void findAns(int[][] pairs) {//O(nlogn)
        int[][] mat = pairs;
        Arrays.sort(mat, Comparator.comparingDouble(o -> o[1]));

        int maxChain = 1;
        int lastEnd = mat[0][1];
        for (int i = 1; i < mat.length; i++) {
            if (lastEnd < mat[i][0]) {
                maxChain++;
                lastEnd = mat[i][1];
            }
        }
        System.out.println("Maximum number of chains possible are " + maxChain);
    }

    public static void main(String[] args) {
        int[][] pairs = {
                { 5, 24 },
                { 39, 60 },
                { 5, 28 },
                { 27, 40 },
                { 50, 90 }
        };
        findAns(pairs);
    }
}
