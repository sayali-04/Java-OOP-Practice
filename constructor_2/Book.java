/*10-12-2026: 
Task-1:Write a Java program to create a class called "Book" with instance variables title, author, and price. Implement a non-parameterized constructor and two parameterized constructors:
-One constructor takes title and author as parameters.
-The other constructor takes title, author, and price as parameters.
-Print the values of the variables for each constructor.
*/

package com.practice.constructor_2;
import java.util.Scanner;
public class Book {

	private String bookTitle;
	private String bookAuthor;
	private double price;
	
	Scanner sc=new Scanner(System.in);
	
	public Book() {
		acceptDetails();
		displayDetails();
	}
	
	public Book(String bookTitle,String bookAuthor) {
		setTitle(bookTitle);
		setAuthor(bookAuthor);
		displayDetails();
	}
	
	public Book(String bookTitle,String bookAuthor,double price) {
		setTitle(bookTitle);
		setAuthor(bookAuthor);
		setPrice(price);
		displayDetails();
	}
	public void setTitle( String t) {
	bookTitle=t;
	}
	public String getTitle() {
		return bookTitle;
	}
	public void setAuthor(String a) {
		bookAuthor=a;
	}
	public String getAuthor() {
		return bookAuthor;
	}
	public void setPrice(double d) {
		price=d;
	}
	public double getPrice() {
		return price;
	}
	
	public void acceptDetails() {
		System.out.println("Enter the Book title:");
		setTitle(sc.nextLine());
		System.out.println("Enter the Book Author:");
		setAuthor(sc.nextLine());
		System.out.println("Enter the Book price:");
		setPrice(sc.nextDouble());
	}
	public void displayDetails() {
		
		System.out.println("-----Book Details-----");
		System.out.println("Book title:"+getTitle());
		System.out.println("Book Author:"+getAuthor());
		System.out.println("Book Price:"+getPrice());
	}
}
