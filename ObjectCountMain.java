package com.practice.constructor_1;

public class ObjectCountMain {

    public static void main(String[] args) {

        ObjectCount obj1 = new ObjectCount();
        ObjectCount obj2 = new ObjectCount();

        ObjectCount obj3 = new ObjectCount(101);
        ObjectCount obj4 = new ObjectCount(102);
        ObjectCount obj5 = new ObjectCount(103);

        System.out.println("Total objects created: " + ObjectCount.getCount());
    }
}