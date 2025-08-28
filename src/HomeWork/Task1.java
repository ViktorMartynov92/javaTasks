package HomeWork;
/* Задать целочисленный массив, состоящий из элементов 0 и 1, Например: [1, 1, 0, 1, 0, 1, 1, 0, 1, 0, 0 ]
Вывести все значения с помощью цикла foreach,
затем через цикл и проверку заменить все 0 на 1, а 1 на 0 и снова с помощью цикла foreach вывести в консоль */

public class Task1 {
    public static void main(String[] args) {
        int[] numbers = new int[]{1, 1, 0, 1, 0, 1, 1, 0, 1, 0, 0};
        for (int element : numbers) {
            System.out.print(element + " ");
        }
        System.out.println();

        for (int i = 0; i < numbers.length; i++) {
            if (numbers[i] != 0) {
                numbers[i] = 0;
            } else {
                numbers[i] = 1;
            }

        }
        for (int chek : numbers) {
            System.out.print(chek + " ");
        }
    }
}
