import java.util.*;

public class MyTwoDAlgorithmsTester {
    public static void main(String[] args) {
        MyTwoDAlgorithms mtda = new MyTwoDAlgorithms();
        int[][] a = {
            {10, 20, 30, 40},
            {50, 60, 70, 80},
            {11, 21, 31, 41},
            {51, 61, 71, 81},
        };
        mtda.print(a);
        System.out.println("row 0 sum: "+mtda.rowSum(a, 0));
        System.out.println("col 0 sum: "+mtda.colSum(a, 0));
        System.out.println("row sums: "+Arrays.toString(mtda.rowSumArray(a)));
        System.out.println("col sums: "+Arrays.toString(mtda.colSumArray(a)));
        System.out.println("diag right: "+mtda.diagonalSumRight(a));
        System.out.println("diag left: "+mtda.diagonalSumLeft(a));
        System.out.println("is magical: "+mtda.isMagic(a));
        System.out.println("row 0 max: "+mtda.rowMax(a, 0));
        System.out.println("col 0 max: "+mtda.colMax(a, 0));
    }
}
