class Solution5 {
    public static  int countOperations(int nums1, int nums2) {
        int c = 0;
        while (nums1 != 0 && nums2 != 0) {
            if (nums1 >= nums2) {
                nums1 = nums1 - nums2;
            } else {
                nums2 = nums2 - nums1;
            }
            c++;
        }
        return c;
    }

    static void main() {
        int nums1 = 2;
        int nums2 = 3;
        System.out.println(countOperations(nums1,nums2));
    }
}