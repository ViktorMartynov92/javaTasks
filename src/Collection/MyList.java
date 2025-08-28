package Collection;

public interface MyList {
    int getMySize();
    void capacityUP();
    void addCustom(String element);
    void removeElement(int index);
    void clearCustom();
    String toString();
    String getElement(int index);
    void removeElement(String someWord);
}
