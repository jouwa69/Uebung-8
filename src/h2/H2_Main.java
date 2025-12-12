package h2;

import java.text.SimpleDateFormat;

public class H2_Main {
    public static void main(String[] args) {
        SimpleList myList = new SimpleList();
        myList.append(12);
        myList.append(45);
        myList.append(66);
        myList.append(12);
        myList.append(45);
        myList.append(60);
        myList.insertAfter(45,4);
        myList.delete(45);
    }
}
