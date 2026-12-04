class Solution2 {
    public  static int countPairs(int[] nums, int k) {
        int c=0;
        for(int i=0;i<nums.length-1;i++){
            for(int j=i+1;j<nums.length;j++){
                if(nums[i]==nums[j] && (i*j)%k==0){
                    c++;
                }
            }
        }
        return c;
    }

    static void main() {
        int[] nums = new int[]{3, 1, 2, 2, 2, 1, 3};
        int k = 2;
        System.out.println(countPairs(nums,k));

    }
}