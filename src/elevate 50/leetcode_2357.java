import java.util.HashSet;

class Solution7 {
    public  static int minimumOperations(int[] nums) {
        HashSet<Integer> set = new HashSet<>();
        for(int num : nums){
            if(num!=0){
                set.add(num);
            }
        }
        return set.size();
    }

    static void main() {
        int[] nums = new int[]{1, 5, 0, 3, 5};
        System.out.println(minimumOperations(nums));
    }

}