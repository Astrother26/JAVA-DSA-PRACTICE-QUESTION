//Given weights of packages and number of days D, find the minimum capacity of the ship so that all packages can be shipped in D days.
//Each day, you can only ship packages in the order they appear.

public class ShipWithinDays {
    public static boolean isFeasible(int[] weights, int days, int capacity) {
        int current = 0, requiredDays = 1;

        for (int w : weights) {
            if (current + w > capacity) {
                requiredDays++;
                current = w;
                if (requiredDays > days) return false;
            } else {
                current += w;
            }
        }

        return true;
    }

    public static int shipWithinDays(int[] weights, int days) {
        int low = 0, high = 0;
        for (int w : weights) {
            low = Math.max(low, w);  // Minimum capacity must be at least max weight
            high += w;               // Maximum capacity is total weight
        }

        int result = high;

        while (low <= high) {
            int mid = (low + high) / 2;
            if (isFeasible(weights, days, mid)) {
                result = mid;
                high = mid - 1;
            } else {
                low = mid + 1;
            }
        }

        return result;
    }

    public static void main(String[] args) {
        int[] weights = {1,2,3,1,1};
        int days = 4;
        System.out.println("Minimum ship capacity: " + shipWithinDays(weights, days)); // Output: 3
    }
}
