package app;


import database.TestConnection;
import model.Book;
import java.util.*;


public class DBpractice {
	public static void main(String[] args) {
		Boolean Active = true;
		Scanner scanner = new Scanner(System.in);
		while(Active == true)
		{
			System.out.println("1. Insert a book");
			System.out.println("2. view the book");
			System.out.println("3. view a particular book");
			System.out.println("Enter your choice:");
			int choice = scanner.nextInt();
			switch(choice)
			{
				case 1:
					addBook();
					break;
			}
		}
	}
	public static void addBook()
	{
		
	}
}