public class MyTwoDAlgorithms {
    public int rowSum(int[][] a, int r) {
        int sum = 0;
        for (int n:a[r]) sum += n;
        return sum;
    }
    public int colSum(int[][] a, int c) {
        int sum = 0;
        for (int[] r:a) {
            sum += r[c];
        }
        return sum;
    }
    public int[] rowSumArray(int[][] a) {
        int[] s = new int[a.length];
        for (int i = 0; i < a.length; i++) {
            s[i] = rowSum(a, i);
        }
        return s;
    }
    public int[] colSumArray(int[][] a) {
        int[] s = new int[a.length];
        for (int i = 0; i < a.length; i++) {
            s[i] = colSum(a, i);
        }
        return s;
    }
    public int diagonalSumRight(int[][] a) {
        int s = 0;
        for (int i = 0; i < a.length; i++) {
            s += a[i][i];
        }
        return s;
    }
    public int diagonalSumLeft(int[][] a) {
        int s = 0;
        for (int i = 0; i < a.length; i++) {
            s += a[a.length-1-i][i];
        }
        return s;
    }
    public boolean isMagic(int[][] a) {
        int n = rowSum(a, 0);

        for (int r:rowSumArray(a)) {
            if (r != n) return false;
        }
        for (int r:colSumArray(a)) {
            if (r != n) return false;
        }

        int diagR = diagonalSumRight(a);
        int diagL = diagonalSumLeft(a);

        return diagR == diagL && diagR == n;
    }
    public int rowMax(int[][] a, int r) {
        int biggest = a[r][0];
        for (int n:a[r]) {
            if (biggest < n) biggest = n;
        }
        return biggest;
    }
    public int colMax(int[][] a, int c) {
        int biggest = a[0][c];
        for (int[] n:a) {
            if (biggest<n[c]) biggest = n[c];
        }
        return biggest;
    }
    public static void print(int[][] a) {
        for (int[] b:a) {
            for (int c:b) {
                System.out.print(c+"  ");
            }
            System.out.println();
        }
    }
}
