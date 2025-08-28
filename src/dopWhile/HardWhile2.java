package dopWhile;
//не получилась
import java.util.Scanner;

/* Пользователь вводит целое число N. Программа должна напечатать лестницу из N строк,
в каждой строке на один символ # больше, чем в предыдущей. Используйте вложенные циклы while. */
public class HardWhile2 {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        int n = scanner.nextInt();
        int column = 1;
        while (column <= n) {

            int line = 0;
            while (line < column) {
                System.out.print("#");
                line++;
            }

            System.out.println();
            column++;
        }
    }
}





