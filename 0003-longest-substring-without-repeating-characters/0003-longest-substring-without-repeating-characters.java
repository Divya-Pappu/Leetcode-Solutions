
class Solution {

    public int lengthOfLongestSubstring(String s) {

        int maxLength = 0;

        int left = 0;

        for (int right = 0; right < s.length(); right++) {

            // Check duplicate characters
            for (int i = left; i < right; i++) {

                if (s.charAt(i) == s.charAt(right)) {

                    left = i + 1;
                    break;
                }
            }

            // Calculate current window length
            int currentLength = right - left + 1;

            if (currentLength > maxLength) {
                maxLength = currentLength;
            }
        }

        return maxLength;
    }
}
