import java.util.Arrays;
import java.util.HashMap;

class Solution1 {
    public  static int[] numberOfPairs(int[] nums) {
        int[] ans = new int[2];
        HashMap<Integer, Integer> map = new HashMap<>();

        for (int num : nums) {
            map.put(num, map.getOrDefault(num, 0) + 1);
        }
        int pairs=0;
        int remaining=0;
        for (int freq : map.values()) {
            pairs += freq / 2;
            remaining += freq % 2;
        }

        ans[0] = pairs;
        ans[1] = remaining;

        return ans;
    }

    static void main() {
        int[] nums = new int[]{1, 3, 2, 1, 3, 2, 2};
        int []yo = numberOfPairs(nums);
        System.out.println(Arrays.toString(yo));
    }
}