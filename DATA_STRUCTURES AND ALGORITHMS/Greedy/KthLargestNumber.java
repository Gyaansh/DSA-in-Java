public class KthLargestNumber {
    static int findKthLargestOdd(int L, int R, int K) {
        int ans;
        if (K < 1 || (R-L+1)/2 > K) {
            return 0;
        } else if (R % 2 == 0) {
            ans = R - (K * 2 - 1);
        } else
            ans = R - (K - 1) * 2;
        return ans;
    }

    public static void main(String[] args) {


        //Test cases
        System.out.println(findKthLargestOdd(-3, 3, 1));
        System.out.println(findKthLargestOdd(-3, 3, 2));
        System.out.println(findKthLargestOdd(-3, 3, 4));
        System.out.println(findKthLargestOdd(-3, 3, 5));

        System.out.println(findKthLargestOdd(2, 10, 3));
        System.out.println(findKthLargestOdd(1, 10, 4));
        System.out.println(findKthLargestOdd(-10, -1, 2));

        System.out.println(findKthLargestOdd(5, 15, 0));
        System.out.println(findKthLargestOdd(7, 7, 1));
        System.out.println(findKthLargestOdd(8, 8, 1));
    }
}
