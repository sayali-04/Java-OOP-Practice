
package com.practice.constructor_1;

import java.util.Scanner;

public class Car {

    private String color;
    private String model;
    private int speed;
    private double price;

    private final Scanner sc = new Scanner(System.in);

    public Car() {
        acceptCarDetails();
        showCarDetails();
    }

    public Car(String color, String model, int speed, double price) {
        setColor(color);
        setModel(model);
        setSpeed(speed);
        setPrice(price);
        showCarDetails();
    }

    public void setColor(String c) {
        color = c;
    }

    public String getColor() {
        return color;
    }

    public void setModel(String m) {
        model = m;
    }

    public String getModel() {
        return model;
    }

    public void setSpeed(int s) {
        speed = s;
    }

    public int getSpeed() {
        return speed;
    }

    public void setPrice(double p) {
        price = p;
    }

    public double getPrice() {
        return price;
    }

    public void acceptCarDetails() {

        System.out.println("Enter the Car Color:");
        setColor(sc.next());
        sc.nextLine();
        System.out.println("Enter the Car Model:");
        setModel(sc.nextLine());
        System.out.println("Enter the Car Speed:");
        setSpeed(sc.nextInt());
        System.out.println("Enter the Car Price:");
        setPrice(sc.nextDouble());
    }

    public void showCarDetails() {

        System.out.println("----Car Details----");
        System.out.println("Car Color: " + getColor());
        System.out.println("Car Model: " + getModel());
        System.out.println("Car Speed: " + getSpeed());
        System.out.println("Car Price: " + getPrice());
    }
}
