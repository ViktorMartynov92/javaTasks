package dopFor;
//Выйти из вложенного цикла при j == 3, но продолжить внешний цикл (break INNER).
public class Middle4 {
    public static void main(String[] args) {
        for (int i = 0; i < 10; i++) {
            INNER:
            for (int j = 0; j < 10; j++) {
                if (j == 3) {
                    break INNER;
                }
                System.out.println(i + " " + j);
            }

        }
    }
}
