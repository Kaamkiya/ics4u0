public class TwoDExerciseSet2 {
    public static void main(String[] args) {
        int[][] values = new int[4][5];
        for (int i = 0; i < values.length; i++) {
            for (int j = 0; j < values[0].length; j++) {
                values[i][j] = j+1;
            }
        }
        print(values);
        System.out.println();

        for (int i = 0; i < values.length; i++) {
            for (int j = 0; j < values[i].length; j++) {
                values[i][j] = i+j;
            }
        }
        print(values);
        System.out.println();

        int[][] matrix = new int[5][5];
        for (int i = 0; i < matrix.length; i++) {
            for (int j = 0; j < matrix[i].length; j++) {
                matrix[i][j] = i==j ? i+1 : 0;
            }
        }
        print(matrix);
        System.out.println();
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
