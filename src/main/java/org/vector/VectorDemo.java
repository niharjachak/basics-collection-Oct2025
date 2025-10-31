package org.vector;

import java.util.LinkedList;
import java.util.Vector;

public class VectorDemo {

    public static void main(String[] args) {

        // Constructor types
//        Vector v = new Vector();

//  when initial capacity is filled it creates new vector with added incremental capacity
//        Vector v=new Vector( 10,  20);
//        Vector b=new Vector(Collection c);

        Vector v=new Vector( 10);
        System.out.println(v.capacity());

        for(int i =0;i<10;i++){
            v.addElement(i);
        }
        v.addElement("nihar");

        System.out.println(v.capacity());
        System.out.println(v);
    }
}
