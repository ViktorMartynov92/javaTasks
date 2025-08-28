package HomeDraw;
/* задачка со * - это сделать елочку с украшениями, звездой сверху и стволом снизу, как в скриншоте */

import java.util.Random;
import java.util.Scanner;

public class Three {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        int size = scanner.nextInt();
        char[][] array = new char[size][size * 2 - 1];
        Random random = new Random();


        for (int i = 0; i < array.length; i++) {
            int startPos = size - i - 1;
            int countSymbol = 2 * i + 1;
            for (int j = 0; j < array[i].length; j++) {
                if (j >= startPos && j < startPos + countSymbol) {
                    array[i][j] = '^';
                } else {
                    array[i][j] = ' ';
                }
            }

        }
        for (int i = 1; i < array.length ; i++) {
            int startPos = size - i - 1;
            int countSymbol = 2 * i + 1;
            for (int j = 0; j < array[i].length; j++) {
                if (array[i][j] == '^' && j > startPos && j < startPos + countSymbol - 1) {
                    if (random.nextInt(10) == 0 ) {
                        array[i][j] = 'о';
                    } else if (array[i][j] == '^' && j > startPos && j < startPos + countSymbol - 1) {
                        if (random.nextInt(5) == 0) {
                            array[i][j] = '$';
                        }

                    }

                }
            }
        }
        for (int i = 0; i < array.length; i++) {
            int star = size - i - 1;
            int mid = (size * 2 - 1) / 2;
            int trunkLeft = mid - 1;
            int trunkRight = mid + 1;
            for (int j = 0; j < array[i].length; j++) {
                if (i == 0 &&  j == star ) {
                    array[i][j] = '*';
                }
                if (i == array.length - 1 && j == trunkLeft) {
                    array[i][j] = '|';
                } else if (i == array.length - 1 && j == trunkRight) {
                    array[i][j] = '|';
                } else if (i == array.length - 1 && j == mid) {
                    array[i][j] = '|';
                } else if (i == array.length - 2 && j == mid) {
                    array[i][j] = '|';
                } else if (i == array.length - 2 && j == trunkLeft) {
                    array[i][j] = '|';
                } else if (i == array.length - 2 && j == trunkRight) {
                    array[i][j] = '|';
                }
            }
        }
        for (int i = 0; i < array.length; i++) {
            int left = ((size * 2 - 1) / 2) - 1;
            int right = ((size * 2 - 1) / 2) + 1;
            for (int j = 0; j < array[i].length; j++) {
                if (i == array.length - 1 && j < left) {
                    array[i][j] = ' ';
                } else if (i == array.length - 2 && j < left) {
                    array[i][j] = ' ';
                } else if (i == array.length - 1 && j > right) {
                    array[i][j] = ' ';
                } else if (i == array.length - 2 && j > right) {
                    array[i][j] = ' ';

                }

            }
        }



        for (char[] arrayOfSymbols : array) {
            for (char symbol : arrayOfSymbols) {
                System.out.print(symbol);
            }
            System.out.println();
        }
    }
}