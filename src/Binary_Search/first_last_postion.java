package Binary_Search;

import java.util.Arrays;

public class first_last_postion {
    public  static int[] searchRange(int[] nums, int target) {
        int n =nums.length;
        int first=-1;
        int second=-1;
        int i=0;
        int j=n-1;
        while(i<=j){
            int mid=i+(j-i)/2;
            if(target==nums[mid]){
                first=mid;
                j=mid-1;
            }if(target>nums[mid]){
                i=mid+1;
            }else {j=mid-1;
            }
        }
        i=0;
        j=n-1;
        while(i<=j){
            int mid=i+(j-i)/2;
            if(target==nums[mid]){
                second=mid;
                i=mid+1;
            }else if(target>nums[mid]){
                i=mid+1;
            }else {j=mid-1;
            }
        }
        return new int[]{first,second};
    }

    static void main() {
        int[] nums = new int[]{5, 7, 7, 8, 8, 10};
        int target = 8;
        System.out.println(Arrays.toString(searchRange(nums, target)));
    }
}
