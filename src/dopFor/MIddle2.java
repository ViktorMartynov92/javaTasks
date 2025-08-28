package dopFor;
//Пропустить конкретную комбинацию (i = 3, j = 2) во вложенных циклах с помощью continue INNER.
public class MIddle2 {
    public static void main(String[] args) {
        for (int i = 0; i < 10; i++) {
            INNER:
            for (int j = 0; j < 10; j++) {
                if (i == 3 && j == 2) {
                    System.out.println("  " + i + " skip " + j);
                    continue INNER;
                }
                System.out.println(i + " completed " + j);

            }

        }
    }
}
