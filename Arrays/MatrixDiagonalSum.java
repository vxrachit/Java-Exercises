
public class MatrixDiagonalSum {
    public static void main(String[] args) {
        int[][] mat = {
                {1,2,3},
                {4,5,6},
                {7,8,9}
        };
        int sump = 0;
        int sums = 0;
        for(int i = 0; i<mat.length; i++){
            for(int j = 0; j < mat[i].length; j++){
                if(i==j) sump += mat[i][j];
                if(i+j == mat.length-1) sums += mat[i][j];
            }
        }
        System.out.println(sump);
        System.out.println(sums);
    }
}