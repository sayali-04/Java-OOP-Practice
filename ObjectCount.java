package com.practice.constructor_1;

public class ObjectCount {

    private static int count = 0;

    public ObjectCount() {
        count++;
    }

    public ObjectCount(int id) {
        count++;
    }

    public static int getCount() {
        return count;
    }

    public void showDetails() {
        System.out.println("Total objects: " + getCount());
    }
}