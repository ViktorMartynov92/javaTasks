package dopWhile;

//1. Вывести чётные числа от 2 до 20.
//С помощью цикла while выведите в консоль все чётные числа от 2 до 20 включительно, каждое с новой строки.
public class Easy1While {
    public static void main(String[] args) {
        int num = 2;
        while (num <= 20) {
            System.out.println(num);
            num+=2;
        }
    }
}
