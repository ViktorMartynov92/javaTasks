package dopArray;

import java.util.Scanner;

//Метод contains(int[] array, int target) возвращает true, если массив содержит заданное значение.

public class dopBase5 {
   static boolean  contains(int[] array, int target) {
        boolean flag = false;
        for (int i = 0; i < array.length; i++) {
            if (array[i] == target) {
                flag = true;
            }

        }
        return flag;
    }

    public static void main(String[] args) {
       int[] array = new int[]{0,1,3,5,8,7,5};
       int target = 6;


        System.out.println(dopBase5.contains(array,target));
    }
}






