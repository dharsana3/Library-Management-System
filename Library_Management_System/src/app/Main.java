package app;
import service.Library;
import java.util.Scanner;

import service.Library;
public class Main
{
	enum Role{
		ADMIN,
		STUDENT
	}
	static int studentCount = 0;
    public static void main(String[] args)
    {
        Scanner scanner = new Scanner(System.in);
        boolean menu = true;
        Library library = new Library();
        int adminId = 101;
        String adminName = "Renu";
        boolean isAdmin = false;
        boolean isStudent = false;
        while(menu)
        {
        	System.out.print("Enter the User id:");
            int userId = scanner.nextInt();
            scanner.nextLine();
            System.out.print("Enter the Usename:");
        	String userName = scanner.nextLine();
        	System.out.print("Enter the Address:");
        	String address = scanner.nextLine();
        	System.out.print("Enter the phone_number:");
        	String phone_number = scanner.nextLine();
        	System.out.print("Enter the EmailId:");
        	String emailId = scanner.nextLine();
        	Role role;
        	if(userId == adminId && userName.equals(adminName))
        	{
        		role = Role.ADMIN;
        		isAdmin = true;
        	}
        	else
        	{
        		role = Role.STUDENT;
        		isStudent = true;
        		studentCount++;
        	}
        	if(role == Role.ADMIN)
        	{
        		System.out.println("================================");
        		System.out.println("You are logged in as an Admin!!");
        		while(isAdmin)
        		{
		        	int choice = 0;
		            System.out.println("================================");
		            System.out.println("1.Add a book");
		            System.out.println("2.View All Book details");
		            System.out.println("3.Add a student");
		            System.out.println("4.View All Student details");
		            System.out.println("5.View particular book's details :");
		            System.out.println("6.View particular Student's details :");
		            System.out.println("7.Exit");
		            System.out.println("Enter your choice:");
		            choice = scanner.nextInt();
		            switch(choice)
		            {
		                case 1:
		                    library.addBook(scanner);
		                    break;
		                case 2:
		                    library.viewBook();
		                    break;
		                case 3:
		                    library.addStudent(scanner);
		                    break;
		                case 4:
		                    library.viewStudent();
		                    break;
		                case 5:
		                	library.viewParticularBook(scanner);
		                	break;
		                case 6:
		                	library.viewParticularStudent(scanner);
		                	break;
		                case 7:
		                    isAdmin = false;
		                    System.out.println(userName + " Logged out!!");
		                    break;
		            }
        		}
        	}
        	else
        	{
        		System.out.println("================================");
        		System.out.println("You are logged in as a Student!!");
        		while(isStudent)
        		{
        			int choice = 0;
		            System.out.println("================================");
		            System.out.println("1.Issue a book");
		            System.out.println("2.Return a Book");
		            System.out.println("3.View particular book's details :");
		            System.out.println("4.Exit");
		            System.out.println("Enter your choice:");
		            choice = scanner.nextInt();
		            switch(choice)
		            {
		            case 1 :
		            	library.issueBook(scanner,userName,studentCount);
		            	break;
		            case 2:
		            	library.returnBook(scanner,userName);
		            	break;
		            case 3:
		            	library.viewParticularBook(scanner);
		            	break;
		            case 4:
		            	isStudent = false;
		            	System.out.println(userName + " Logged out!!");
	                    break;
		            }
        		}
        	}
        }
    }
}