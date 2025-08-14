//You are given an infinite sorted array (or one too large to know the length). Find the index of a given target.

class InfiniteArraySearch {
    // Simulating infinite array
    public static int get(int[] arr, int index) {
        if (index >= arr.length) return Integer.MAX_VALUE;
        return arr[index];
    }

    public static int search(int[] arr, int target) {
        int start = 0, end = 1;
        while (get(arr, end) < target) {
            start = end;
            end *= 2;
        }

        // Standard binary search
        while (start <= end) {
            int mid = start + (end - start) / 2;
            int value = get(arr, mid);
            if (value == target) return mid;
            else if (value > target) end = mid - 1;
            else start = mid + 1;
        }

        return -1;
    }

    public static void main(String[] args) {
        int[] arr = {3, 5, 7, 10, 15, 20, 25, 30, 40, 50, 60, 70};
        int target = 25;
        System.out.println("Index of target: " + search(arr, target));
    }
}
