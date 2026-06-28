package com.saniya;
import java.util.Scanner;
 class Book{
	 private int bookId;
	 private String bookName;
	 private String authorName;
	 public int getBookId() {
		 return bookId;
	 }
	 public void setBookId(int bookId) {
		 this.bookId = bookId;
	 }
	 public String getBookName() {
		 return bookName;
	 }
	 public void setBookName(String bookName) {
		 this.bookName = bookName;
	 }
	 public String getAuthorName() {
		 return authorName;
	 }
	 public void setAuthorName(String authorName) {
		 this.authorName = authorName;
	 }
 }

public class BookDemo {
	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		Book book = new Book();
		
		System.out.print("Enter Book ID:");
		book.setBookId(sc.nextInt());
		sc.nextLine();
		
		System.out.println("Enter Book Name:");
		book.setBookName(sc.nextLine());
		
		System.out.println("Enter Author Name:");
		book.setAuthorName(sc.nextLine());
		
		System.out.println("\nBook Details:");
		System.out.println("Book ID:" + book.getBookId());
		System.out.println("Author Name:" + book.getAuthorName());
		
		sc.close();
		
		
		
		
		
	}

}
