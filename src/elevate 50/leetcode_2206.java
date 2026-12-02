import java.util.Arrays;

class  Solution {
public static  boolean divideArray(int[] nums) {
    Arrays.sort(nums);
    boolean ans = false;
    for(int i=0;i<=nums.length-2;i+=2){
        int j=i+1;
        if(nums[j]==nums[i]){
            ans = true ;


        } else return false ;

    }
    return ans;
}

    static void main() {
        int[] nums = new int[]{3, 2, 3, 2, 2, 2};
        System.out.println(divideArray(nums));
    }
}