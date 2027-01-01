package Binary_Search_L3;

public class Capacity_1011 {
    public  static int shipWithinDays(int[] weights, int days) {
        int sum=0;int max=weights[0];
        for(int k : weights){
            sum=sum+k;
            max=Math.max(max,k);
        }
        int start= max;
        int end=sum;
        int ans=sum;
        while(start<=end){
            int mid=(start+end)/2;
            if(isvalid(weights,days,mid)==true){
                ans=mid;
                end=mid-1;
            }else {
                start=mid+1;
            }
        }
        return ans;
    }
    public  static boolean isvalid(int []weights,int days,int mid){
        int cuweight=0;
        int cudays=1;
        for(int e: weights){
            if(cuweight + e >mid){
                cudays++;
                cuweight=e;
            }else {
                cuweight=cuweight+e;
            }
        }
        return cudays <= days;
    }

    static void main() {
        int[] weights = new int[]{1, 2, 3, 4, 5, 6, 7, 8, 9, 10};
        int days = 5;
        System.out.println(shipWithinDays(weights, days));
    }
}
