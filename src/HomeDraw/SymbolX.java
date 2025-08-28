package HomeDraw;

/* также пользователь задает величину квадратного рисунка, где по диагоналям будет символ Х,
чтобы в итоге получался рисунок "Х" из этих же символов, остальные ячейки просто содержат пробел */

import java.util.Scanner;

public class SymbolX {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        int canvas = scanner.nextInt();

        char[][] array = new char[canvas][canvas];
        for (int i = 0; i < array.length; i++) {
            for (int j = 0; j < array[i].length; j++) {
                array[i][j] = ' ';
            }
        }
        for (int i = 0; i < array.length; i++) {
            array[i][i] = 'X';
            array[i][array.length - 1 - i] = 'X';

        }
        for (char[] element : array) {
            for (char symbol : element) {
                System.out.print(symbol);
            }
            System.out.println();
        }
    }
}
