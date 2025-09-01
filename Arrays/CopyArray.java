import java.util.Arrays;

public class CopyArray {
    public static void main(String[] args) {
        int[] arr1 = {1,2,3};
        int[] arr2 = arr1;
        arr1[2] = 9;
        System.out.println(Arrays.toString(arr1));
        System.out.println(Arrays.toString(arr2));
        int[] arr3 = {1,2,3};
        int[] arr4 = Arrays.copyOf(arr3, arr3.length);
        arr4[2] = 7;
        System.out.println(Arrays.toString(arr3));
        System.out.println(Arrays.toString(arr4));
    }
}