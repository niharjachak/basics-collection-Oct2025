package org.list;

import java.util.ArrayList;
import java.util.Collection;

public class ArrayListDemo2 {
    public static void main(String[] args) {
        // declaring an arraylist of type object

        ArrayList a = new ArrayList();

        a.add("A");
        a.add(10);
        a.add(null);
        a.add(false);
        System.out.println(a);
        a.remove(1);
        System.out.println();
        System.out.println(a);
        a.add(3,"NIhar Jachak");
        System.out.println(a.get(2));
    }
}
