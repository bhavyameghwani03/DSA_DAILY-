package Binary_Search;

public class implementation {
    public  static int search(int[] nums, int target) {
        int i=0;
        int j=nums.length-1;
        while(i<=j){
            int mid=i+(j-i)/2;
            if(target==nums[mid]){
                return mid;
            } if(target>nums[mid]){
                i=mid+1;
            }else j=mid-1;

        }
        return -1;
    }

    static void main() {
        int[] nums = new int[]{-1, 0, 3, 5, 9, 12};
        int target = 9;
        System.out.println(search(nums,target));
    }
    
}
