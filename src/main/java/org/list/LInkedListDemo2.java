package org.list;

import java.util.LinkedList;

public class LInkedListDemo2 {
    public static void main(String[] args) {
        LinkedList l = new LinkedList();

        l.add("30");
        l.add(null);
        l.add("Bhaskar");
        l.addFirst("nihar");
        l.set(3,false);
        l.addLast("Ninja");

        System.out.println(l);
        System.out.println(l.removeFirst());

    }
}
