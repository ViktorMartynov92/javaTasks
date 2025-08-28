package dopWhile;
import java.util.Scanner;
//2. Найти произведение чисел от 1 до N.
//Пользователь вводит число N. Используя while, вычислите произведение всех чисел от 1 до N (то есть факториал N).
public class EasyWhile2 {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        int n = scanner.nextInt();
        int product = 1;
        int num = 1;
        while (num <= n) {
            product = product * num;
            num++;
        }
        System.out.println(product);
        }

    }

