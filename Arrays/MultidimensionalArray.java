import java.util.Scanner;

public class MultidimensionalArray {
    public static void main(String[] args) {
        int[][] arr = new int[3][3];

        for(int i = 0; i < arr.length; i++){
            for(int j = 0; j < arr.length; j++){
                arr[i][j] = (i+1)*(j+1);

                System.out.print(arr[i][j] + " ");
            }
            System.out.println();
        }
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter rows: ");
        int a = sc.nextInt();
        System.out.print("Enter columns: ");
        int b = sc.nextInt();
        extended(a, b);
    }
    public static void extended(int a, int b) {
        int[][] arr = new int[a][b];

        for(int i = 0; i < arr.length; i++){
            for(int j = 0; j < arr.length; j++){
                arr[i][j] = (i+1)*(j+1);

                System.out.print(arr[i][j] + "\t");
            }
            System.out.println();
        }
    }
}