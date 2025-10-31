package org.set;

import java.util.HashSet;
import java.util.Set;

public class HashSetExample {

    public static void main(String[] args) {

        // in a hashset only one null value is allowed
        // insertion order is not maintained
        // the data cannot be sorted
        //searching is fast here
        Set<String> set = new HashSet<>();
        set.add("Mango");
        set.add("Grapes");
        set.add("Papaya");
        set.add("Avocado");
        set.add(null);
        set.add("Apple");
        set.add("Pear");

        System.out.println("The set is: "+set);
        System.out.println();

        //storing different datatypes in a set

        Set<Object> set2= new HashSet<>();
        set2.add(123);
        set2.add("Nihar");
        set2.add(false);
        set2.add('c');
        set2.add(69.69);
        set2.add(21313242323L);

        System.out.println(set2);
    }

}
