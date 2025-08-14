//You are given an array pages[] where each element represents the number of pages in a book, and m students.
//Allocate books in contiguous order such that the maximum number of pages assigned to a student is minimized.

public class boookAllocation {
    public static boolean isPossible(int[] pages, int students, int maxPages) {
        int count = 1;
        int sum = 0;

        for (int page : pages) {
            if (page > maxPages) return false; // One book > maxPages → invalid

            if (sum + page > maxPages) {
                count++;
                sum = page;
            } else {
                sum += page;
            }
        }

        return count <= students;
    }

    public static int allocateBooks(int[] pages, int students) {
        if (students > pages.length) return -1;  // Not enough books

        int low = 0, high = 0;
        for (int p : pages) {
            low = Math.max(low, p);  // max of single book
            high += p;               // sum of all pages
        }

        int result = high;

        while (low <= high) {
            int mid = (low + high) / 2;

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
        System.out.println("Minimum pages: " + allocateBooks(pages, students)); // Output: 113
    }
}
