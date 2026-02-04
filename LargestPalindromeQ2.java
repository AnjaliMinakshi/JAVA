// You are given a string S, which consists entirely of decimal digits (0–9). Using digits from S, create a palindromic number with the largest possible decimal value. You should use at least one digit, and you can reorder the digits.
// A palindromic number remains the same when its digits are reversed; for instance, "7", "44" or "83238". Any palindromic number you create should not have any leading zeros, such as in "0990" or "010".
// For example, decimal palindromic numbers that can be created from "8199" are:
// "1", "8", "9", "99", "919", and "989".
// Among them, "989" has the largest value.
// Write a function:
// char * solution(char *S);
// that, given a string S of N digits, returns the string representing the palindromic number with the largest value.
// Examples:
// 1.	Given "39878", your function should return "898".
// 2.	Given "00900", your function should return "9".
// 3.	Given "0000", your function should return "0".
// 4.	Given "54321", your function should return "5".
// Write an efficient algorithm for the following assumptions:
// •	N is an integer within the range [1-100,000];
// •	string S is made only of digits (0–9).



public class LargestPalindromeQ2 {
        public static String solution(String S) {
        int[] freq = new int[10];

        // Step 1: Count frequency of digits
        for (char c : S.toCharArray()) {
            freq[c - '0']++;
        }

        StringBuilder left = new StringBuilder();

        // Step 2: Build left half (largest digits first)
        for (int d = 9; d >= 0; d--) {
            int pairs = freq[d] / 2;

            // Avoid leading zero
            if (d == 0 && left.length() == 0) continue; 

            for (int i = 0; i < pairs; i++) {
                left.append(d);
            }
            freq[d] -= pairs * 2;
        }

        // Step 3: Choose the largest middle digit
        String middle = "";
        for (int d = 9; d >= 0; d--) {
            if (freq[d] > 0) {
                middle = String.valueOf(d);
                break;
            }
        }

        // Step 4: Build right half
        String right = new StringBuilder(left).reverse().toString();

        // Step 5: Final result
        String result = left.toString() + middle + right;

        // Handle all-zero case
        if (result.length() == 0) return "0";

        return result;
    }

    public static void main(String[] args) {
        System.out.println(solution("39878")); // 898
        System.out.println(solution("00900")); // 9
        System.out.println(solution("95489")); //989
        System.out.println(solution("0000"));  // 0
        System.out.println(solution("54321")); // 5
    }

}
