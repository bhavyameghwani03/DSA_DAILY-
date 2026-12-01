package Array_L3;

public class trapping_rainwater {
    public  static int trap(int[] height) {
        int n = height.length;
        int[] left = new int[n];
        int maxleft=0;
        for(int i=0;i<n;i++){
            left[i]=maxleft;
            maxleft=Math.max(maxleft,height[i]);
        }
        int[] right = new int[n];
        int maxright=0;
        for(int i=n-1;i>=0;i--){
            right[i]=maxright;
            maxright=Math.max(maxright,height[i]);
        }
        int c=0;
        for(int i=0;i<n;i++){
            int sum =Math.min(left[i],right[i])-height[i];
            if(sum>0){
                c=c+sum;
            }
        }

        return c;



    }

    static void main() {
        int[] height = new int[]{0, 1, 0, 2, 1, 0, 1, 3, 2, 1, 2, 1};
        System.out.println(trap(height));
    }
}
