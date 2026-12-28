package Binary_Search;

public class peak_element {
    public  static int peakIndexInMountainArray(int[] arr) {
        int i=0;
        // int k=0;
        int j=arr.length-1;
        while(i<j){
            int mid=i+(j-i)/2;
            if(arr[mid]>arr[mid+1]){
                //   k=mid;
                j=mid;
            }else {
                i=mid+1;
            }
        }
        return i;
    }

    static void main() {
        int[] arr = new int[]{0, 1, 0};
        System.out.println(peakIndexInMountainArray(arr));
    }
}
