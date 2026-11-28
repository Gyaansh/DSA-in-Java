import java.util.Arrays;
import java.util.Comparator;

public class FractionalKnapsack {
    // for sorted
    static void knapsack(int[] val, int[] wei, int W) {
        float[][] ratio = new float[val.length][2];
        // initialize the ratio matrix
        for (int i = 0; i < ratio.length; i++) {
            ratio[i][0] = i;
            ratio[i][1] = val[i] / (float) wei[i];
        }
        // Sort 2D array
        Arrays.sort(ratio, Comparator.comparingDouble((float[] o) -> o[1]).reversed());

        float maxVal = 0;
        for (int i = 0; i < ratio.length && W > 0; i++) {
            int idx = (int) ratio[i][0];
            float currWeight = wei[idx];
            if (currWeight <= W) {
                maxVal += val[idx];
                W -= currWeight;
            } else {
                maxVal += ratio[i][1] * W;
                W = 0;
            }
        }

        System.out.println("Max Value: " + maxVal);
    }

    public static void main(String[] args) {
        int[] value = { 60, 100, 120 };
        int[] weight = { 10, 20, 30 };
        int W = 50;
        knapsack(value, weight, W);

    }
}
