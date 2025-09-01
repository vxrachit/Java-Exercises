import java.util.Arrays;
public class StaticVsDynamicInitialization {
    public static void main(String[] args) {
        int[] arr = new int[5]; // dynamic
        int[] arr2 = {10,20,30,40,50}; // static

        for(int i = 0; i<arr.length; i++){
            arr[i] = i*i;
        }
        System.out.println(Arrays.toString(arr));
        System.out.println(Arrays.toString(arr2));

    }
}
