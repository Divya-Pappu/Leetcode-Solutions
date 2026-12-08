
class Solution {

    public String longestPalindrome(String s) {

        int start = 0;
        int maxLength = 1;

        for (int i = 0; i < s.length(); i++) {

            // Odd length palindrome
            int len1 = expand(s, i, i);

            // Even length palindrome
            int len2 = expand(s, i, i + 1);

            int len = 0;

            if (len1 > len2) {
                len = len1;
            } else {
                len = len2;
            }

            if (len > maxLength) {

                maxLength = len;

                start = i - (len - 1) / 2;
            }
        }

        return s.substring(start, start + maxLength);
    }

    // Method to check palindrome
    public int expand(String s, int left, int right) {

        while (left >= 0 && right < s.length()) {

            if (s.charAt(left) == s.charAt(right)) {

                left--;
                right++;

            } else {

                break;
            }
        }

        return right - left - 1;
    }
}
