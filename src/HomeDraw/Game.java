package HomeDraw;

/* отрисовываем игровое поле для игры в крестики-нолики,
размер задается пользователем опять же, пример 3 на 3 на скриншоте */

import java.util.Scanner;

public class Game {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        int size = scanner.nextInt();
        char[][] array = new char[size][size];

        for (int i = 0; i < array.length; i++) {
            for (int j = 0; j < array[i].length; j++) {
                array[i][j] = '.';
            }
        }
        System.out.print("  ");
        for (int j = 0; j < array.length; j++) {
            System.out.print(j + " ");
        }
        System.out.println();

        for (int i = 0; i < array.length; i++) {
            System.out.print(i + " ");

            for (int j = 0; j < array.length; j++) {
                System.out.print(array[i][j] + " ");
            }
            System.out.println();
        }
    }
}


