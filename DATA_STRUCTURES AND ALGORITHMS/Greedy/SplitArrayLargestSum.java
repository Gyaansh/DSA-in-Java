public class SplitArrayLargestSum {

    // Checks whether we can split the array
    // into at most k subarrays with max sum <= limit
    static boolean isPossible(int[] arr, int k, int limit) {

        int subarrays = 1;
        int currentSum = 0;

        for (int num : arr) {

            if (currentSum + num <= limit) {
                currentSum += num;
            } else {
                subarrays++;
                currentSum = num;
            }

            if (subarrays > k) {
                return false;
            }
        }

        return true;
    }

    static int splitArray(int[] arr, int k) {

        int low = 0;
        int high = 0;

        // Find binary search range
        for (int num : arr) {
            low = Math.max(low, num);
            high += num;
        }

        int ans = high;

        while (low <= high) {

            int mid = low + (high - low) / 2;

            if (isPossible(arr, k, mid)) {
                ans = mid;
                high = mid - 1;
            } else {
                low = mid + 1;
            }
        }

        return ans;
    }

    public static void main(String[] args) {

        int[] arr = { 1, 2, 3, 4 };
        int k = 3;

        System.out.println(splitArray(arr, k));
    }
}
