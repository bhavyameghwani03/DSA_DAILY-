package SORTING_ALGORITHM;

public class first_missing_element {
    public  static int firstMissingPositive(int[] nums) {
        int n= nums.length ;
        int i=0;
        while(i<n){
            if(nums[i]>0 && nums[i]<=n && i+1 !=nums[i] && nums[i]!=nums[nums[i]-1]){
                swap(nums,i,nums[i]-1);
            }
            else {
                i++;
            }
        }
        for(int j=0;j<n;j++){
            if(nums[j]!=j+1){
                return j+1;
            }
        }
        return i+1;
    } public static void swap(int[] nums,int a,int b){
        int temp=nums[a];
        nums[a]=nums[b];
        nums[b]=temp;
    }

    static void main() {
        int[] nums = new int[]{1, 2, 0};
        System.out.println(firstMissingPositive(nums));
    }
}
