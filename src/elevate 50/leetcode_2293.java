class Solution12 {
    public  static int minMaxGame(int[] nums) {
        int n = nums.length;
        if (n == 1) {
            return nums[0];
        }
        int[] nnums = new int[n / 2];
        for (int i = 0; i < nnums.length; i++) {
            if (i % 2 == 0) {
                nnums[i] = Math.min(nums[2 * i], nums[2 * i + 1]);
            } else {
                nnums[i] = Math.max(nums[2 * i], nums[2 * i + 1]);
            }
        }
        return minMaxGame(nnums);
    }

    static void main() {
        int[] nums = new int[]{1, 3, 5, 2, 4, 8, 2, 2};
        System.out.println(minMaxGame(nums));
    }
}