import java.util.HashSet;

class Solution3 {
    public  static int findFinalValue(int[] nums, int original) {
        int ans =original;
        HashSet<Integer> set = new HashSet<>();
        for(int i=0;i<nums.length;i++){
            set.add(nums[i]);
        }
        while(set.contains(original)){
            original=2*original;
            ans = original;

        }
        return ans;
    }

    static void main() {
        int[] nums = new int[]{5, 3, 6, 1, 12};
        int original = 3;
        System.out.println(findFinalValue(nums,original));
    }
}