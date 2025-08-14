//Given boards[] and k painters, paint all boards such that the maximum time taken by a painter is minimized.
//Each painter paints contiguous boards, and painting 1 unit takes 1 unit time.

class PaintersPartition {
    public static boolean isPossible(int[] boards, int painters, int maxTime) {
        int count = 1, timeSum = 0;
        for (int board : boards) {
            if (board > maxTime) return false;
            if (timeSum + board > maxTime) {
                count++;
                timeSum = board;
            } else {
                timeSum += board;
            }
        }
        return count <= painters;
    }

    public static int minTime(int[] boards, int painters) {
        int low = 0, high = 0;
        for (int b : boards) {
            low = Math.max(low, b);
            high += b;
        }

        int result = high;
        while (low <= high) {
            int mid = low + (high - low) / 2;
            if (isPossible(boards, painters, mid)) {
                result = mid;
                high = mid - 1;
            } else {
                low = mid + 1;
            }
        }
        return result;
    }

    public static void main(String[] args) {
        int[] boards = {10, 20, 30, 40};
        int painters = 2;
        System.out.println("Minimum time required: " + minTime(boards, painters));
    }
}
