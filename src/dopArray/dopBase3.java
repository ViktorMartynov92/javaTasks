package dopArray;
import java.util.Scanner;
//Напишите метод reverseArray(int[] array), который возвращает новый массив с элементами в обратном порядке.
public class dopBase3 {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        int[] array = new int[5];
        int[] reverseArray = new int[array.length];
        for (int i = 0; i < array.length; i++) {
            array[i] = scanner.nextInt();
            reverseArray[i] = array[i];
        }
        for (int i = reverseArray.length - 1; i >= 0; i--) {
            System.out.println(reverseArray[i]);
        }
    }
}


