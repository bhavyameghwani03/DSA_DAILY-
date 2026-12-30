package Binary_Search_L3;

public class median_of_sorted_array {
    public static  double findMedianSortedArrays(int[] nums1, int[] nums2) {
        int m = nums1.length;
        int n = nums2.length;
        int start = 0;
        int end = m;
        if (m > n) {
            return findMedianSortedArrays(nums2, nums1);
        }
        while (start <= end) {
            int mid1 = (start + end) / 2;
            int mid2 = (m + n + 1) / 2 - mid1;

            int l1 = mid1 == 0 ? Integer.MIN_VALUE : nums1[mid1 - 1];
            int r1 = mid1 == m ? Integer.MAX_VALUE : nums1[mid1];

            int l2 = mid2 <= 0 ? Integer.MIN_VALUE : nums2[mid2 - 1];
            int r2 = mid2 >= n ? Integer.MAX_VALUE : nums2[mid2];

            if (l1 <= r2 && l2 <= r1) {
                if ((m + n) % 2 == 0) {
                    return (Math.max(l1, l2) + Math.min(r1, r2)) / 2.0;
                } else {
                    return Math.max(l1, l2);
                }
            }
            if (l1 > r2) {
                end = mid1 - 1;
            } else {
                start = mid1 + 1;
            }
        }
        return 0.0;
    }

    static void main() {
        int[] nums1 = new int[]{1, 3};
        int[] nums2 = new int[]{2};
        System.out.println(findMedianSortedArrays(nums1,nums2));
    }
}
