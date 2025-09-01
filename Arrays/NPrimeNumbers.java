import java.util.Arrays;
public class NPrimeNumbers {
    public static void main(String[] args) {

        System.out.println(Arrays.toString(generatePrime(10)));

    }
    static int[] generatePrime(int n) {
        int[] arr = new int[n];
        int j = 0;
        for(int i = 1; j< n ; i++) {
            if(checkPrime(i)){
                arr[j] = i;
                j++;
            }
        }
        return arr;
    }
    public static boolean checkPrime(int n) {
        if(n == 2 || n == 3) return true;
        if(n <=1) return false;
        if(n % 2 == 0 || n % 3 == 0) return false;
        for(int i = 5; i <= Math.sqrt(n); i+=6) {
            if(n % i == 0 || n%(i+2) == 0) return false;
        }
        return true;
    }
}
