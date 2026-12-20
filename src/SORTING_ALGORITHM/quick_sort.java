package SORTING_ALGORITHM;

import java.util.Arrays;

public class quick_sort {
     public static void sort(int[] arr,int a,int b){
         int left =a;
         int right=b;
         if(a<b){
             int pivot = par(arr,a,b);
             sort(arr,a,pivot-1);
             sort(arr,pivot+1,b);
         }

     } public static int par(int[] arr, int a, int b){
         int pivot = arr[a];
         int i=a+1;
         int j=b;
        while (i <= j) {
            while (i <= j && arr[i] < pivot) i++;
            while (i <= j && arr[j] > pivot) j--;
            if (i < j) {
                swap(arr, i, j);
            }
        }
        swap(arr,j,a);
        return j;
    }
    public static void swap(int[] arr,int a,int b){
         int temp =arr[a];
         arr[a]=arr[b];
         arr[b]=temp;
    }

    static void main() {
        int[] arr = { 8,4,7,3,105,-45,-64,98};
        sort(arr,0,arr.length-1);
        System.out.println(Arrays.toString(arr));
    }
}
