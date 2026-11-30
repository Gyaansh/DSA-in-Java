public class EqualSubString {
    public static void main(String[] args) {
        String str = "LRRRRLLRLLRL";
        int r = 0, l = 0;
        int n = str.length();
        int total = 0;
        for (int i = 0; i < n; i++) {
            if (str.charAt(i) == 'L') {
                l++;
            } else {
                r++;
            }
            if (l == r)
                total++;
        }
        System.out.println("Equal substring: " + total);
    }
}
