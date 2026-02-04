//You are given an implementation of a function:
// int solution(int A[], int N, int X);
// This function, when given an array A of N integers, sorted in non-decreasing order, and some integer X, looks for X in A.
// If X is present in A, then the function returns the position of (some) occurrence of X in A. Otherwise, the function returns -1.
// For example, given the following array:
// A[0] = 1
// A[1] = 2
// A[2] = 5
// A[3] = 9
// A[4] = 9
// and X = 5, the function should return 2, as A[2] = 5.
// Assume that:
// •	N is an integer within the range [0-100,000];
// •	each element of array A is an integer within the range [-2,000,000,000-2,000,000,000];
// •	array A is sorted in non-decreasing order;
// •	X is an integer within the range [-2,000,000,000-2,000,000,000].
// In your solution, focus on correctness.
// The performance of your solution will not be the focus of the assessment.

// ==================================================================================================================================================

public class BinarySearchExampleQ1 {
        // This function searches for X in sorted array A
    public static int solution(int[] A, int N, int X) {
        int left = 0;
        int right = N - 1;
        // Binary Search Loop
        while (left <= right) {
            // Safe mid calculation (prevents integer overflow)
            int mid = (left + right)/ 2;

            if (A[mid] == X) {
                return mid;           // Element found
            } else if (A[mid] < X) {
                left = mid + 1;       // Search right half
            } else {
                right = mid - 1;      // Search left half
            }
        }

        // Element not found
        return -1;
    }

    // Main function to test the solution
    public static void main(String[] args) {

        int[] A = {1, 2, 5, 9, 9};
        int N = A.length;

        int X = 5;

        int result = solution(A, N, X);

        if (result != -1) {
            System.out.println("Element " + X + " found at index: " + result);
        } else {
            System.out.println("Element " + X + " not found in the array");
        }
    }

}
