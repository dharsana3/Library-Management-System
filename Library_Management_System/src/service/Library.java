package service;
import java.util.Scanner;

import model.Book;
import model.Student;
import database.TestConnection;

import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import java.util.HashMap;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.SQLException;

public class Library
{
    List<Book> book = new ArrayList<>();
    Map<Integer,Student> student = new HashMap<>();
    public void addBook(Scanner scanner)
    {
    	System.out.println("Enter the Book Id:");
        int book_id = scanner.nextInt();
        scanner.nextLine();
        System.out.println("Enter the title:");
        String title = scanner.nextLine();
        System.out.println("Enter the author:");
        String author = scanner.nextLine();
        try (Connection conn = TestConnection.getConnection()){
        	String sql = "INSERT INTO books (book_id, title, author) VALUES (?, ?, ?)";
            PreparedStatement stmt = conn.prepareStatement(sql);
            stmt.setInt(1, book_id);
            stmt.setString(2, title);
            stmt.setString(3, author);

            int rowsInserted = stmt.executeUpdate();
            if (rowsInserted > 0) {
                System.out.println("Book has been added successfully to the database.");
            }
        } catch (SQLException e) {
            System.out.println("Error inserting book: " + e.getMessage());
        }
    }
    public void addStudent(Scanner scanner)
    {
    	System.out.println("Enter the Student Id:");
        int student_id = scanner.nextInt();
        scanner.nextLine();
        System.out.println("Enter the name:");
        String name = scanner.nextLine();
        student.put(student_id, new Student(student_id,name));
        System.out.println("Student has been added successfully.");
    }
    public void viewBook()
    {
    	try(Connection conn = TestConnection.getConnection())
    	{
    		String sql = "SELECT * FROM Book";
    		PreparedStatement stmt = conn.prepareStatement(sql);
    		var res = stmt.executeQuery();
	    	for(Book b : book)
	    	{
	    		System.out.println("--------------------------------");
	    		System.out.println("Book Id: " + res.getInt("book_id"));
	    	    System.out.println("Title: " + res.getString("title"));
	    	    System.out.println("Author: " + res.getString("author"));
	    	    System.out.println("Issued :" + (res.getBoolean("isIssued") == true ? "Yes" : "No"));
	    	    if(res.getBoolean("isIssued"))
					System.out.println("Book Issued by : " + res.getBoolean("issuedBy"));
	    	    System.out.println("--------------------------------");
	    	}
    	}
    	catch(SQLException e){
    		System.out.println("Exception catched !"+ e.getMessage());
    	}
    }
    public void viewStudent()
    {
        for(Map.Entry<Integer, Student> entry : student.entrySet())
        {
            int id = entry.getKey();
            Student s = entry.getValue();
            System.out.println("Student id: "+ id);
            System.out.println("Student Name: "+ s.student_name);
            System.out.println("No of books Issued by " + s.student_name + " : " + s.booksInHand);
            System.out.println(s.student_name + " Issued Books : ");
            if(s.booksInHand == 0) 
        		System.out.println("None!!");
            else
            {
            	for (Map.Entry<Integer, String> entryBook : s.issuedBooks.entrySet()) {
            		System.out.println(entryBook.getValue());
            	}
            }
            System.out.println("-------------------------------");
        }
    }
    public void issueBook(Scanner scanner, String userName,int studentCount)
    {
    	boolean found = false;
    	try(Connection conn = TestConnection.getConnection())
    	{
    		viewBook();
    		scanner.nextLine();
    		System.out.println("Enter the book name : ");
    		String requestedBook = scanner.nextLine();
    		String sql = "SELECT * FROM Books WHERE title = ?";
    		PreparedStatement stmt = conn.prepareStatement(sql);
    		var res = stmt.executeQuery();
    		for(Book b : book)
    		{
    			if(requestedBook.equals(res.getString("title")))
    			{
    				if(res.getBoolean("isIssued") == false)
    				{
	    				for(Student s : student.values())
	    				{
	    					if(s.student_name.equals(userName))
	    					{
	    						if(s.booksInHand < 3)
	    						{
	    							++s.booksInHand;
		    						b.issuedBy = s.student_name;
		    						s.issuedBooks.put(res.getInt(""),requestedBook);
		    						found = true;
		    						break;
	    						}
	    						else
		    					{
		    						System.out.println("You have reached you maximum limit.");
		    						return;
		    					}
	    					}
	    				}
	    				if(found)
	    				{
		    				System.out.println(requestedBook + " is Issued to " + userName);
		    				b.isIssued = !b.isIssued;
		    				break;
	    				}
    				}
    				else
        			{
        				System.out.println(requestedBook + " has been issued already.");    	
        				return;
        			}
    			}
    		}
    		if(!found)
    		System.out.println("Sorry. The Book is not available.");    	
    	}
    	catch(SQLException e)
    	{
    		System.out.println("There is no book in the library");
    	}
    }
    public void returnBook(Scanner scanner,String userName)
    {
    	scanner.nextLine();
    	System.out.println("Enter the book name : ");
    	String returningBook = scanner.nextLine();
    	System.out.println("Enter the book id : ");
    	int returningId = scanner.nextInt();
    	for(Book b : book)
    	{
    		if(b.title.equals(returningBook))
    		{
    			b.isIssued = !b.isIssued;
    			for(Student s : student.values())
    			{
    				if(s.student_name.equals(userName))
    				{
    					--s.booksInHand;
    					b.issuedBy = null;
    					s.issuedBooks.remove(returningId,returningBook);
    					break;
    				}
    			}
    		}
    	}
    	System.out.println(returningBook +  " book has been returned successfully!!");
		return;
    }
    public void viewParticularBook(Scanner scanner)
    {
    	scanner.nextLine();
    	System.out.println("Enter the book name :");
    	String searchBook = scanner.nextLine();
    	for(Book b : book)
    	{
    		if(searchBook.equals(b.title))
    		{
    			System.out.println(searchBook + " Book's Details :");
    			System.out.println("Book Id : " + b.book_id);
    			System.out.println("Author : " + b.author);
    			System.out.println("Book issued : " + (b.isIssued ? "Yes" : "No"));
    			if(b.isIssued)
    				System.out.println("Book Issued by : " + b.issuedBy);
    		}
    	}
    }
    
    
    public void viewParticularStudent(Scanner scanner)
    {
    	scanner.nextLine();
    	System.out.println("Enter the Student name : ");
    	String searchStudent = scanner.nextLine();
    	for(Map.Entry<Integer, Student> entry : student.entrySet())
        {
            int id = entry.getKey();
            Student s = entry.getValue();
            if(searchStudent.equals(s.student_name))
    		{
		        System.out.println("Student id: "+ id);
		        System.out.println("Student Name: "+ s.student_name);
		        System.out.println("No of books Issued by " + s.student_name + " : " + s.booksInHand);
		        System.out.println(s.student_name + " Issued Books : ");
		        if(s.booksInHand == 0) 
		    		System.out.println("None!!");
		        else
		        {
		        	for (Map.Entry<Integer, String> entryBook : s.issuedBooks.entrySet()) {
		        		System.out.println(entryBook.getValue());
		        	}
		        }
		        System.out.println("-------------------------------");
    		}
        }
    }
}