import java.util.Arrays;

public class ReverseAnArray {
    public static void main(String[] args) {
        int[] arr = {1,2,3,4,5};
        int[] arr2 = {1,2,3,4,5};
        System.out.println(Arrays.toString(arr));
        reverse(arr);
        System.out.println(Arrays.toString(arr));
        System.out.println(Arrays.toString(arr2));
        recurse(arr2, 0, arr2.length-1);
        System.out.println(Arrays.toString(arr2));
    }
    static void reverse(int[] arr){
        int l = 0;
        int r = arr.length-1;
        while(l<r){
            int tmp = arr[l];
            arr[l] = arr[r];
            arr[r] = tmp;
            l++;
            r--;
        }
    }
    static void recurse(int[] arr, int l, int r){
        if(l>=r) return;
        int tmp = arr[l];
        arr[l] = arr[r];
        arr[r] = tmp;
        recurse(arr, l+1, r-1);
    }
}