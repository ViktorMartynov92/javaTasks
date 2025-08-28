package Collection;
/* ArrayList с типом стринг:
1 создать класс MyArrayList
2 в нем методы: add, remove, getSize, get, clear
3 протестировать работу всех методов в мейне, поработать со списком */

import java.util.Arrays;


public class MyArrayList implements MyList {
    private int capacity = 10;
    private String[] elements = new String[capacity];
    private int mySize;

    public int getMySize() {
        return mySize;
    }

    public void capacityUP() {
        capacity = elements.length + (elements.length / 2);
        elements = Arrays.copyOf(elements, capacity);
    }

    public void addCustom(String element) {
        if (mySize == elements.length) {
            capacityUP();
        }
        elements[mySize] = element;
        mySize++;

    }

    public void removeElement(int index) {
        if (index < 0 || index >= mySize) {
            System.out.println("Wrong index");
        } else if (index == mySize) {
            elements[index] = null;
            mySize--;
        } else {
            for (int i = index; i < mySize; i++) {
                elements[i] = elements[i + 1];
            }
            elements[mySize] = null;
            mySize--;
        }


    }

    public void clearCustom() {
        for (int i = 0; i < mySize; i++) {
            elements[i] = null;
        }
        mySize = 0;
    }

    @Override
    public String toString() {
        if (mySize == 0) {
            return "[]";
        }

        StringBuilder str = new StringBuilder();
        str.append("[");
        for (int i = 0; i < mySize; i++) {
            str.append(elements[i]);
            if (i < mySize - 1) {
                str.append(", ");
            }
        }
        str.append("]");
        return str.toString();
    }

    //printElement
    /*public String getElement(int index) {
        if(index < 0 || index >= mySize){
            return "Wrong index";
        }

        return "[" + elements[index] + "]";

    }*/
    public String getElement(int index) {
        if (index < 0 || index >= mySize) {
            return "Wrong index";
        }

        return elements[index];

    }

    public void removeElement(String someWord) {
        int indexRemove = -1;

        for (int i = 0; i < mySize; i++) {
            if(someWord.equals(elements[i])) {
                indexRemove = i;
                break;
            }
        }
        if(indexRemove == -1) {
            System.out.println("Element is missing");
            return;
        }
        removeElement(indexRemove);
//        for (int i = indexRemove; i < mySize; i++) {
//            elements[i] = elements[i + 1];
//        }
//        elements[mySize] = null;
//        mySize--;

    }
}





