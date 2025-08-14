//Find the floor value of the square root of a non-negative integer x.

public class SquareRoot {
    public static int sqrt(int x) {
        if (x < 2) return x;
        int low = 1, high = x / 2, ans = 1;

        while (low <= high) {
            int mid = low + (high - low) / 2;
            if ((long)mid * mid == x) return mid;
            if ((long)mid * mid < x) {
                ans = mid;
                low = mid + 1;
            } else high = mid - 1;
        }

        return ans;
    }

    public static void main(String[] args) {
        System.out.println("Square root of 26: " + sqrt(26));
    }
}
