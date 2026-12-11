
package com.practice.constructor_1;

public class ObjectCount {

    private static int count = 0;
    private int id;

    public ObjectCount() {
        count++;
    }
    public ObjectCount(int id) {
        this.id = id;
        count++;
    }
    public int getId() {
        return id;
    }
    public static int getCount() {
        return count;
    }
    public void showDetails() {
        System.out.println("Total objects: " + getCount());
    }
    
}
