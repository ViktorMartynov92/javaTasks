package Collection;

import java.util.ArrayList;

public class Test {
    public static void main(String[] args) {
    MyArrayList list = new MyArrayList();
    list.addCustom("KIA");
    list.addCustom("Volvo");
    list.addCustom("Audi");
    list.addCustom("BMW");
    list.addCustom("VAZ");
    list.addCustom("Toyota");
    list.addCustom("Subaru");
    list.addCustom("Reno");
    list.addCustom("Tesla");
    list.addCustom("Ford");
    list.addCustom("Opel");
    list.addCustom("Mazda");



        System.out.println(list);
        System.out.println();
        list.removeElement("Signa");
        System.out.println();
        list.removeElement("Volvo");
        list.removeElement(7);
        System.out.println(list);
        System.out.println();
        System.out.println(list.getElement(5));
        System.out.println();
        System.out.println("Колл-во элементов в списке = " + list.getMySize());

    }

}
