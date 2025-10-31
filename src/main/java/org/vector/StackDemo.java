package org.vector;

import java.util.Stack;

public class StackDemo {
    public static void main(String[] args) {
        Stack<Object> s = new Stack<>();
        s.push('A');
        s.push(6969);
        s.push("Nihar");
        s.push(12.4);
        s.push(32.4f);
        s.push(3231324134l);

        System.out.println(s);
        System.out.println(s.isEmpty());
        System.out.println(s.peek());
        System.out.println(s.pop());
        System.out.println(s.search("Nihar"));
    }
}
