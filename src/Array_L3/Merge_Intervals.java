
package Array_L3;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

public class Merge_Intervals {
    public  static int[][] merge(int[][] intervals) {
        Arrays.sort(intervals, (a, b) -> Integer.compare(a[0], b[0]));
        List<int[]> list = new ArrayList();
        for (int[] interval : intervals){
            int size= list.size();
            if(size==0 || list.get(size-1)[1]<interval[0]){
                list.add(interval);
            }else {
                list.get(size-1)[1]=Math.max(list.get(size-1)[1],interval[1]);
            }
        }
        int size= list.size();
        int[][]ans = new int [size][2];
        for(int i=0;i<size;i++){
            ans[i]=list.get(i);
        }
        return ans;
    }

    static void main() {
        int[][] arr ={{1, 3}, {2, 6}, {8, 10}, {15, 18}};
        int[][] result = merge(arr);
        System.out.println(Arrays.deepToString(result));
    }
}
