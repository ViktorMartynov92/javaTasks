package dopFor;
//Найти первую пару (i, j) от 1 до 10, где i * j > 30, и выйти из всех циклов с помощью break OUTER.
public class Middle1 {
    public static void main(String[] args) {
        OUTER:
        for (int i = 1; i < 10; i++) {
            for (int j = 1; j < 10; j++) {
                if (i * j > 30) {
                    System.out.println(i + " and " + j);
                    break OUTER;
                }
                System.out.println();
            }

        }
    }
}
