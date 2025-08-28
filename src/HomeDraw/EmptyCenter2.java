package HomeDraw;

/* Пользователь вводит число, число == размер (прямоугольник заполнен ' # ' , а центр заполнен символом ' - '
 * с использованием двумерного массива и без */
import java.util.Scanner;

public class EmptyCenter2 {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        int size = scanner.nextInt();

        int i = 0;
        while (i < size) {
            int j = 0;
            while (j < size) {
                if (i != 0 && j != 0 && i < size - 1 && j < size - 1 ) {
                    System.out.print("-");
                } else {
                    System.out.print("#");
                }
                j++;
            }
            System.out.println();
            i++;
        }
    }

}
