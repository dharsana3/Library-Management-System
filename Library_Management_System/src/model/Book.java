package model;
public class Book
{
	int book_id;
    String title;
    String author;
    boolean isIssued;
    String issuedBy;
    public Book(int book_id,String title, String author){
    	this.book_id = book_id;
        this.title = title;
        this.author = author;
        this.isIssued = false;
        this.issuedBy = null;
    }
}