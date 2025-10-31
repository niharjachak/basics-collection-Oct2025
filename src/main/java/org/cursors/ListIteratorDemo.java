package org.cursors;

import java.util.LinkedList;
import java.util.ListIterator;

public class ListIteratorDemo {
    public static void main(String[] args) {
        LinkedList<String> list= new LinkedList<>();
        list.add("Nihar");
        list.add("Jachak");
        list.add("Vishal");
        list.add("Chirag");
        list.add("Abdul");

        System.out.println(list);

        ListIterator itr= list.listIterator();
        while (itr.hasNext()){
            String str= (String)itr.next();
            System.out.print(str+" ");
            System.out.println();
            if(str.equals("Abdul")){
                itr.remove();
                System.out.print("removed succesfully! ");
            }
            if(str.equals("Jachak")){
                itr.set("king");

            }

            if(str.equals("Vishal")){
                itr.add("Bablu");
            }
        }
        System.out.println(list);


    }
}
