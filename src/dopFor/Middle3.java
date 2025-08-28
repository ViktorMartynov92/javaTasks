package dopFor;

//Подсчитать количество комбинаций (i, j), где i + j == 7.
public class Middle3 {
    public static void main(String[] args) {
        int count = 0;
        for (int i = 0; i < 10; i++) {
            for (int j = 0; j < 10; j++) {
                if (i + j == 7) {
                    count++;


                }

            }
        }
        System.out.println(count);
    }
}
