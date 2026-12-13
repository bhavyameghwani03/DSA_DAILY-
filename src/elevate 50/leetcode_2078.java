class Solution10 {
    public  static int maxDistance(int[] nums) {
        int ans1 = 0;
        int ans2=0;
        int k=0;
        int j = nums.length - 1;

        for (int i = 0; i < nums.length; i++) {
            if (nums[j] != nums[i]) {
                ans1 = (j - i);
                break;
            }

        }
        for (int i = nums.length-1; i>=0; i--) {
            if (nums[j] != nums[i]) {
                ans2 = (i-k);
                break;
            }

        }
        ans1= Math.max(ans1,ans2);
        return ans1;
    }

    static void main() {
      int[]  colors = {1,1,1,6,1,1,1};
        System.out.println(maxDistance(colors));
    }
}