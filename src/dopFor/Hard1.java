package dopFor;

public class Hard1 {
    public static void main(String[] args) {
        for (int i = 0; i < 5; i++) {
            for (int j = 0; j < 5; j++) {
                if (i == 2 && j == 2) {
                    System.out.print("X\t");
                } else {
                    System.out.print(i + j + "\t");
                }
            }
            System.out.println();
        }
    }
}