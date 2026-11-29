package Array_L3;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

public class three_sum {
    public  static List<List<Integer>> threeSum(int[] nums) {
        Arrays.sort(nums);
        List<List<Integer>> list = new ArrayList();
        for (int i = 0; i < nums.length - 2; i++) {
            if (i > 0 && nums[i] == nums[i - 1]) {
                continue;
            }
            int j = i + 1;
            int z = nums.length - 1;
            while (z > j) {
                if (nums[i] + nums[j] + nums[z] == 0) {
                    List<Integer> temp = new ArrayList<>();
                    temp.add(nums[i]);
                    temp.add(nums[j]);
                    temp.add(nums[z]);
                    list.add(temp);
                    z--;
                    j++;
                    while (j < z && nums[j] == nums[j - 1]) {
                        j++;
                    }

                    while (j < z && nums[z] == nums[z + 1]) {
                        z--;
                    }
                } else if (nums[i] + nums[j] + nums[z] > 0) {
                    z--;
                } else
                    j++;

            }

        }
        return list;
    }

    static void main() {
        int[] nums = new int[]{-1, 0, 1, 2, -1, -4};
        System.out.println(threeSum(nums ));
    }
}
