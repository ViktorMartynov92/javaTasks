package HomeDraw;

/* также пользователь задает величину квадратного рисунка, где по диагоналям будет символ Х,
чтобы в итоге получался рисунок "Х" из этих же символов, остальные ячейки просто содержат пробел */

import java.util.Scanner;

public class SymbolX2 {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        int size = scanner.nextInt();

        int i = 0;
        while (i < size) {
            int j = 0;
            while (j < size) {
                if (i == j || j == size - 1 - i) {
                    System.out.print("X");
                } else {
                    System.out.print(" ");
                }
                j++;
            }
            System.out.println();
            i++;
        }


    }
}
