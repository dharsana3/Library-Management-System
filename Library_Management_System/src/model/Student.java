package model;
import java.util.Map;
import java.util.HashMap;

public class Student
{
	int booksInHand;
	int student_id;
    String student_name;
    int count = 0;
    Map<Integer,String> issuedBooks;
    public Student(int id,String name)
    {
    	this.student_id = id;
    	this.student_name = name;
        this.booksInHand = 0;
        this.issuedBooks = new HashMap<>(); 
    }
}