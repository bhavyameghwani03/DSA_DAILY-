package SORTING_ALGORITHM;

public class quick_sort {
     public static void sort(int[] arr,int a,int b){
         int left =a;
         int right=b;
         while(a<b){
             int pivot = par(arr,a,b);
             sort(arr,a,pivot-1);
             sort(arr,pivot+1,b);
         }

     } public static int par(int[] arr, int a, int b){
         int pivot = arr[a];
         
    }
}
