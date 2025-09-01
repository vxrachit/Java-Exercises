import java.util.Arrays;
import java.util.Objects;

public class ArrayOfString {
    public static void main(String[] args) {
        String[] str = {"abc","ijk", "mno", "pqr", "xyz"};
        System.out.println(findName(str, "mno"));
        System.out.println(Arrays.stream(str).anyMatch("abc"::equals));
    }
    static boolean findName(String[] arr, String name){
        boolean flag = false;
        for(String s : arr){
            if(Objects.equals(s, name)) flag = true;
        }
        return flag;
    }
}
