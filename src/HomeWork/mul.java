package HomeWork;

public class mul {
    public static int[][] MULTIPLICATION_TABLE;

    public static void main(String[] args) {
        //напишите тут ваш код
        int row = 10;
        int col = 10;
        MULTIPLICATION_TABLE = new int[row][col];
        for (int i = 0; i < row; i++) {
            MULTIPLICATION_TABLE[i][0] = (i + 1);
            System.out.print(MULTIPLICATION_TABLE[i][0] + " ");
            if (i == 0) {
                for (int j = 0; j < col - 1; j++) {
                    MULTIPLICATION_TABLE[i][j] = (j + 2);
                    System.out.print("\t" + MULTIPLICATION_TABLE[i][j]);
                }
                System.out.println();
            } else {
                for (int j = 1; j < col; j++) {
                    MULTIPLICATION_TABLE[i][j] = (i + 1) * (j + 1);
                    System.out.print("\t" + MULTIPLICATION_TABLE[i][j]);
                }
                System.out.println();
            }

        }
    }
}
