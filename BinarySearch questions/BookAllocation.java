/*Given n books with pages[] and m students, allocate books so that the maximum number of pages a student reads is minimized.
1.One book per student minimum
2.Books are allocated in contiguous order
*/

class BookAllocation {
    public static boolean isPossible(int[] pages, int students, int maxPages) {
        int count = 1, sum = 0;
        for (int page : pages) {
            if (page > maxPages) return false;
            if (sum + page > maxPages) {
                count++;
                sum = page;
            } else {
                sum += page;
            }
        }
        return count <= students;
    }

    public static int findMinimumPages(int[] pages, int students) {
        int low = 0, high = 0;
        for (int p : pages) {
            low = Math.max(low, p);
            high += p;
        }

        int result = high;
        while (low <= high) {
            int mid = low + (high - low) / 2;
            if (isPossible(pages, students, mid)) {
                result = mid;
                high = mid - 1;
            } else {
                low = mid + 1;
            }
        }
        return result;
    }

    public static void main(String[] args) {
        int[] pages = {12, 34, 67, 90};
        int students = 2;
        System.out.println("Minimum pages: " + findMinimumPages(pages, students));
    }
}
