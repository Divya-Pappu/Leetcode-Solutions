
class Solution {

    public double findMedianSortedArrays(int[] nums1, int[] nums2) {

        // Make sure nums1 is the smaller array
        if (nums1.length > nums2.length) {
            return findMedianSortedArrays(nums2, nums1);
        }

        int m = nums1.length;
        int n = nums2.length;

        int low = 0;
        int high = m;

        while (low <= high) {

            int i = (low + high) / 2;
            int j = (m + n + 1) / 2 - i;

            int left1 = Integer.MIN_VALUE;
            int left2 = Integer.MIN_VALUE;

            int right1 = Integer.MAX_VALUE;
            int right2 = Integer.MAX_VALUE;

            // Find left and right values of nums1
            if (i < m) {
                right1 = nums1[i];
            }

            if (i > 0) {
                left1 = nums1[i - 1];
            }

            // Find left and right values of nums2
            if (j < n) {
                right2 = nums2[j];
            }

            if (j > 0) {
                left2 = nums2[j - 1];
            }

            // Check correct partition
            if (left1 <= right2 && left2 <= right1) {

                // Odd number of elements
                if ((m + n) % 2 == 1) {

                    if (left1 > left2) {
                        return left1;
                    } else {
                        return left2;
                    }
                }

                // Even number of elements
                else {

                    int maxLeft;

                    if (left1 > left2) {
                        maxLeft = left1;
                    } else {
                        maxLeft = left2;
                    }

                    int minRight;

                    if (right1 < right2) {
                        minRight = right1;
                    } else {
                        minRight = right2;
                    }

                    return (maxLeft + (double) minRight) / 2;
                }
            }

            // Move binary search left
            else if (left1 > right2) {
                high = i - 1;
            }

            // Move binary search right
            else {
                low = i + 1;
            }
        }

        return 0.0;
    }
}
