package com.practice.constructor_1;
import java.util.Scanner;
public class Book {

	private int id;
	private String name;
	private String author;
	private double price;
	private int quantity;
	private double book_total;
	
	Scanner sc=new Scanner(System.in);
	
	public Book() {
		acceptDetails();
		showDetails();
	}
	public Book(int id,String name,String author,double price,int quantity) {
		setId(id);
		setName(name);
		setAuthor(author);
		setPrice(price);
		setQuantity(quantity);
		showDetails();
	}
	public void setId(int i) {
		id=i;
	}
	public int getId() {
		return id;
	}
	public void setName(String n) {
		name=n;
	}
	public String getName() {
		return name;
	}
	
	public void setAuthor(String a) {
		author=a;
	}
	public String getAuthor() {
		return author;
	}
	public void setPrice(double p) {
		price=p;
	}
	public double getPrice() {
		return price;
	}
	public void setQuantity(int q) {
		quantity=q;
	}
	public int getQuantity() {
		return quantity;
	}
	
	public double getBook_total() {
		return book_total;
	}
	public void setBook_total(double bt) {
		book_total = bt;
	}
	public void calculateTotal() {
		setBook_total(getPrice()*getQuantity());
	}
	
	public void acceptDetails() {

		System.out.println("Enter the Book Id:");
		setId(sc.nextInt());
		sc.nextLine();
		System.out.println("Enter the Book Name:");
		setName(sc.nextLine());
		System.out.println("Enter the Book Author:");
		setAuthor(sc.nextLine());
		System.out.println("Enter the Book Price:");
		setPrice(sc.nextDouble());
		System.out.println("Enter the Book Quantity:");
		setQuantity(sc.nextInt());
	}
	
	public void showDetails() {
		
		calculateTotal();
		System.out.println("-----Book Details-----");
		System.out.println("Book Id:"+getId());
		System.out.println("Book Name:"+getName());
		System.out.println("Book Author:"+getAuthor());
		System.out.println("Book Price:"+getPrice());
		System.out.println("Book Quantity:"+getQuantity());
		System.out.println("Book Total: " + getBook_total());
	
	}
	
}
