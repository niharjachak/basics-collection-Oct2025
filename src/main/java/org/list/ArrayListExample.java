package org.list;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

public class ArrayListExample {
    public static void main(String[] args) {

        //IMPLEMENTATION OF WRAPPER CLASSES;

        int a=10;
//        int b=null;
        Integer x=10;
        Integer y=null;

        // DECLARING LIST HERE
        List<Integer> list = new ArrayList<>();


        list.add(12);
        list.add(3);
//        list.add(null);
        list.add(23);
        list.add(9);
        list.add(2);
        list.add(42);
        list.add(69);
        list.add(69);
        list.add(69);


        System.out.println("The arrayList is:  "+ list);
        System.out.println();
        list.remove(6);
        System.out.println("The arrayList is:  "+ list);
        System.out.println();
        System.out.println(list.indexOf(69));
        System.out.println();
        System.out.println("Element at 4th idx is "+list.get(4));
        System.out.println("-------------------------------------");
        System.out.print("Before Sorting: ");
        for(Integer it : list){
            System.out.print(it+" ");
        }
        System.out.println("|");
        System.out.println("-------------------------------------");

        Collections.sort(list);

        System.out.print("After Sorting: ");
        for(Integer it : list){
            System.out.print(it+" ");
        }
        System.out.println(" |");
        System.out.println("-------------------------------------");
    }
}
