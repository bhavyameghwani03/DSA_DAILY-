package Binary_Search;

public class search_insert_position {
    public static  int searchInsert(int[] nums, int target) {
        int i=0;
        int j=nums.length-1;
        while(i<=j){
            int mid=i+(j-i)/2;
            if(target==nums[mid]){
                return mid;
            }if(target <nums[mid]){
                j=mid-1;
            }else i=mid+1;
        }
        return i;
    }

    static void main() {
        int[] nums = new int[]{1, 3, 5, 6};
        int target = 5;
        System.out.println(searchInsert(nums,target));
    }

}
