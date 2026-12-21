package SORTING_ALGORITHM;

public class missing_number {
    public static  int missingNumber(int[] nums) {
        int n= nums.length ;
        int i=0;
        while(i<n){
            if(nums[i]==i){
                i++;
            } else if (nums[i] < n && nums[i] != nums[nums[i]]) {
                swap(nums, i, nums[i]);
            } else {
                i++;
            }

        }
        for(int j=0;j<n;j++){
            if(nums[j]!=j){
                return j;
            }
        }
        return n;
    }
    public static void swap(int[] nums,int a,int b){
        int temp=nums[a];
        nums[a]=nums[b];
        nums[b]=temp;
    }

    static void main() {
        int[] nums = new int[]{3, 0, 1};
        System.out.println(missingNumber(nums));
    }
}
