import java.util.Scanner;
import java.util.InputMismatchException;

public class Menu {
	
	private Scanner scanner = new Scanner(System.in);
	Library library = new Library();
	
	private Member currentMember = null;
	private Admin currentAdmin = null;
	
	private boolean loggedIn = false;
	
	public Menu() {
		
		while(true) {
			int choice1 = 0;
			
			boolean correctChoice1 = false;
			while(!correctChoice1) {
				try {
					if(library.members.isEmpty()) {
						System.out.println("Choose the following:");
						System.out.println("1. Create account\n2. Login as admin\n3. Exit");
					}
					else {
						System.out.println("Choose the following:");
						System.out.println("1. Create account\n2. Login as member/admin\n3. Exit");
					}
					choice1 = scanner.nextInt();
					correctChoice1 = true;
				}
				catch(InputMismatchException e) {
					System.out.println("Please enter a valid choice!");
					scanner.nextLine();
				}
			}
			
			switch(choice1){
			case 1:
				createAccount();
				break;
			case 2:
				login();
				if(loggedIn) {
					if(currentMember != null) {
						memberMenu();
					}
					else if(currentAdmin != null) {
						adminMenu();
					}
				}
				loggedIn = false;
				currentAdmin = null;
				currentMember = null;
				break;
			case 3:
				System.exit(0);
				
			}
		}
	}
	
	public void createAccount() {
		
		System.out.println("Enter the username:");
		String username = scanner.next();
		System.out.println("Enter the email:");
		String email = scanner.next();
		System.out.println("Enter the password:");
		String password = scanner.next();
		System.out.println("Enter membership you want(normal - $5 | premium - $10:");
		String membership = scanner.next();
		library.addMember(username, email, password, membership);
		
	}
	
	public void login() {
		
		int choice2 = 0;
		
		boolean correctChoice2 = false;
		while(!correctChoice2) {
			try {
				
				System.out.println("1. Login as member\n2. Login as admin");
				choice2 = scanner.nextInt();
				correctChoice2 = true;
				
			}
			catch(InputMismatchException e) {
				
				System.out.println("Please enter a valid choice");
				scanner.nextLine();
				
			}
		}
		
		switch(choice2) {
		case 1:
			System.out.println("Enter your username:");
			String enteredName = scanner.next();
			Member member = library.checkMember(enteredName);
			if(member == null) {
				System.out.println("No such user exists!");
			}
			else {
				System.out.println("Enter your password:");
				String enteredPassword = scanner.next();
			    if(member.getPassword().equals(enteredPassword)) {
			    	System.out.println("You have logged in successfully!");
			    	loggedIn = true;
			    	currentMember = member;
			    }
			}
			break;
		case 2:
			System.out.println("Enter your username:");
			String enteredAdmin = scanner.next();
			Admin admin = library.checkAdmin(enteredAdmin);
			if(admin == null) {
				System.out.println("No such user exists!");
			}
			else {
				System.out.println("Enter your password:");
				String enteredPassword = scanner.next();
			    if(admin.getPassword().equals(enteredPassword)) {
			    	System.out.println("You have logged in successfully!");
			    	currentAdmin = admin;
			    	loggedIn = true;
			    }
			}
			break;
		}
	}
	
	public void adminMenu() {
		
		int choice3 = 0;
		
		boolean runningAM = true;
		while(runningAM) {
			
			boolean correctChoice3 = false;
			while(!correctChoice3) {
				try {
					System.out.println("1. Add book\n2. Remove book\n3. Remove member\n4. Add member\n5. Add admin\n6. See books\n7. See members\n8. Leave");
					choice3 = scanner.nextInt();
					correctChoice3 = true;
				}
				catch(InputMismatchException e) {
					System.out.println("Please enter a valid choice!");
					scanner.nextLine();
				}
			}
			
			switch(choice3) {
			case 1:
				System.out.println("Enter the name:");
				String name = scanner.next();
				System.out.println("Enter the author:");
				String author = scanner.next();
				System.out.println("Enter the year:");
				int year = scanner.nextInt();
				System.out.println("Enter the genre:");
				String genre = scanner.next();
				System.out.println("Enter the total copies:");
				int totalCopies = scanner.nextInt();
				System.out.println("Enter the id:");
				String id1 = scanner.next();
				currentAdmin.addBook(name, author, year, genre, totalCopies, id1);
				break;
			case 2:
				System.out.println("Enter the book id:");
				String id2 = scanner.next();
				currentAdmin.removeBook(id2);
				break;
			case 3:
				System.out.println("Enter the member's id:");
				String id3 = scanner.next();
				currentAdmin.removeMember(id3);
				break;
			case 4:
				System.out.println("Enter the username:");
				String username = scanner.next();
				System.out.println("Enter the email:");
				String email = scanner.next();
				System.out.println("Enter the password:");
				String password = scanner.next();
				System.out.println("Enter membership you want(normal - $5 | premium - $10:");
				String membership = scanner.next();
				library.addMember(username, email, password, membership);
				break;
			case 5:
				System.out.println("Enter the username:");
				String name1 = scanner.next();
				System.out.println("Enter the password:");
				String password1 = scanner.next();
				System.out.println("Enter the id:");
				String id = scanner.next();
				library.addAdmin(name1, password1, id);
				break;
			case 6:
				library.showBooks();
				break;
			case 7:
				library.showMembers();
				break;
			case 8:
				runningAM = false;
				break;
			}
			
		}
		
	}
	
	public void memberMenu() {
		
		int choice4 = 0;
		
		boolean runningMM = true;
		while(runningMM) {
			
			boolean correctChoice4 = false;
			while(!correctChoice4) {
				try {
					System.out.println("1. Borrow a book\n 2. Return a book\n3. Search books\n4. Leave");
					choice4 = scanner.nextInt();
					correctChoice4 = true;
				}
				catch(InputMismatchException e) {
					System.out.println("Please enter a valid choice");
					scanner.nextLine();
				}
			}
			switch(choice4) {
			case 1:
			    System.out.println("Search by:\n1. ID\n2. Name\n3. Author\n4. Genre\n5. Year");
			    int searchChoice = scanner.nextInt();
			    Book book = null;
			    switch(searchChoice) {
			        case 1: System.out.println("Enter ID:"); book = library.searchId(scanner.next()); break;
			        case 2: System.out.println("Enter name:"); book = library.searchName(scanner.next()); break;
			        case 3: System.out.println("Enter author:"); book = library.searchAuthor(scanner.next()); break;
			        case 4: System.out.println("Enter genre:"); book = library.searchGenre(scanner.next()); break;
			        case 5: System.out.println("Enter year:"); book = library.searchYear(scanner.nextInt()); break;
			    }
			    if (book != null && book.getAvailableCopies() > 0) {
			        boolean canBorrow = currentMember.getMembership().equalsIgnoreCase("premium") 
			            ? currentMember.canBorrowPremium() 
			            : currentMember.canBorrowNormal();
			        if (canBorrow) {
			            book.borrowBook();
			            currentMember.borrowBook();
			            System.out.println("You have borrowed: " + book.getName());
			        } else {
			            System.out.println("You have reached your borrow limit!");
			        }
			    } else if (book != null) {
			        System.out.println("No copies available!");
			    }
			    break;
			case 2:
			    System.out.println("Enter the book ID to return:");
			    String returnId = scanner.next();
			    Book returnBook = library.searchId(returnId);
			    if (returnBook != null) {
			        returnBook.returnBook();
			        currentMember.returnBook();
			        System.out.println("You have returned: " + returnBook.getName());
			    }
			    break;
			case 3:
			    library.showBooks();
			    break;
			case 4:
			    runningMM = false;
			    break;
			}
		}
	}
	
}
