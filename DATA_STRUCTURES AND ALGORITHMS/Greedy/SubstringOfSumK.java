public class SubstringOfSumK {
    // Similar to Indian coins
    static void findStr(int n, int k) {// n => length, k => sum
        StringBuilder ans = new StringBuilder("");
        int rep;
        int curr = 0;
        for (int i = 26; i > 0; i--) {
            if (i < k) {
                rep = k / i;
                k -= i * rep;
                curr = i + 96;
                System.out.print(rep + " ");
                System.out.print((char)curr);
            }
        }
        System.out.println(ans);
    }

    public static void main(String[] args) {
        findStr(5, 42);
    }
}
