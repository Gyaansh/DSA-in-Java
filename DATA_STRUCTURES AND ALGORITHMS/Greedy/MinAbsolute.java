import java.util.Arrays;

class MinAbsolute {
    public static void main(String[] args) {// O(n logn)
        int[] a = { 4, 1, 8, 7 };
        int[] b = { 2, 3, 6, 5 };
        Arrays.sort(a);
        Arrays.sort(b);

        int ans = 0;
        for (int i = 0; i < b.length; i++) {
            ans += Math.abs(a[i] - b[i]);
        }
        System.out.println("Minimum absolute difference for pairs is: " + ans);
    }
}