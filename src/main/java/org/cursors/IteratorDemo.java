package org.cursors;

import java.util.ArrayList;
import java.util.Iterator;

public class IteratorDemo {
    public static void main(String[] args) {

        ArrayList<Object> arr= new ArrayList<>();
        for(int i =0;i<8;i++){
            arr.add(i);
        }
        arr.add("Nihar");
        arr.add(false);
        arr.add('b');
        arr.add(2934.4f);

        System.out.println(arr);

        Iterator<Object> i =arr.iterator();

        while(i.hasNext()){
            Object element = i.next();

            if( element instanceof Integer){
                System.out.println(element +" is an Integer");
            }
            else{
                System.out.println(element+" is not an Integer");
            }
        }
    }
}
