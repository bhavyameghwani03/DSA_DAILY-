package Array_L3;

public class container_with_most_water {
    public  static int maxArea(int[] height) {
        int i = 0;
        int j = height.length - 1;
        int area = 0;
        for (int k = 0; k < height.length; k++) {
            int currentarea = (Math.min(height[i], height[j])) * (j - i);
            area = Math.max(area, currentarea);
            if (height[i] <height[j]) {
                i++;
            } else
                j--;
        }
        return area;
    }

    static void main() {
        int[] height = new int[]{1, 8, 6, 2, 5, 4, 8, 3, 7};
        System.out.println(maxArea(height));
    }
}
