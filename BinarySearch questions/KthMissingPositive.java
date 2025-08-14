//Given a sorted array of positive integers and a number k, return the kth missing positive number.

public class KthMissingPositive {
    public static int findKthPositive(int[] arr, int k) {
        int low = 0, high = arr.length - 1;

        while (low <= high) {
            int mid = (low + high) / 2;
            int missing = arr[mid] - (mid + 1);  // How many missing till mid
            if (missing < k) {
                low = mid + 1;
            } else {
                high = mid - 1;
            }
        }

        return low + k;
    }

    public static void main(String[] args) {
        int[] arr = {2, 3, 4, 7, 11};
        int k = 5;
        System.out.println("Kth missing: " + findKthPositive(arr, k));  // Output: 9
    }
}
