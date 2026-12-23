package SORTING_ALGORITHM;

import java.util.ArrayList;
import java.util.List;

public class finding_dispear_number {
    public  static List<Integer> findDisappearedNumbers(int[] nums) {
        List<Integer> list = new ArrayList<>();
        int n = nums.length;
        int i = 0;
        while (i < n) {
            if (nums[i] == i+1) {
                i++;
            } else if (nums[i] <=n && nums[i] != nums[nums[i]-1]) {
                swap(nums, i, nums[i]-1);
            } else {
                i++;
            }
        }

        for (int j = 0; j < n; j++) {
            if ( nums[j] == j+1) {
                continue;
            }
            else if (nums[j] != j+1) {
                list.add(j+1);
            }

        }


        return list;

    }

    public static void swap(int[] nums, int a, int b) {
        int temp = nums[a];
        nums[a] = nums[b];
        nums[b] = temp;
    }

    static void main() {
        int[] nums = new int[]{4, 3, 2, 7, 8, 2, 3, 1};
        System.out.println(findDisappearedNumbers(nums));
    }
}
