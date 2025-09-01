import java.util.Arrays;

public class SortingAndSearching {
    public static void main(String[] args) {
        int[] arr = {7,2,9,4,1};
        int[] arr2 = {7,2,9,4,1};
        Arrays.sort(arr);
        int index = Arrays.binarySearch(arr, 4);
        System.out.println(Arrays.toString(arr));
        System.out.println(index);

        Arrays.parallelSort(arr2);
        System.out.println(Arrays.toString(arr2));
    }
}

//[1,2,3, [], 1,2]