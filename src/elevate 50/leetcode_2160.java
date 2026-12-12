import java.util.Arrays;

class Solution7 {
    public  static int minimumSum(int num) {
        int [] arr = new int[4];
        int i=0;
        while(num!=0){
            int digit= num%10;
            num=num/10;
            arr[i]=digit;
            i++;
        }
        Arrays.sort(arr);
        int num1=arr[0]*10 + arr[2];
        int nums2=arr[1]*10 + arr[3];
        return num1+nums2;
    }

    static void main() {
        int num = 2932;
        System.out.println(minimumSum(num));
    }
}