import java.util.Scanner;
import java.util.InputMismatchException;

public class Menu {
	
	private Member currentMember = null;
	private Admin currentAdmin = null;
	
	private Scanner scanner = new Scanner(System.in);
	private Library library = new Library();
	private AdminMenu adminMenu = new AdminMenu(scanner, library);
	
	private boolean loggedIn = false;
	
	public Menu() {

	}
	
	public void menu() {
		while(true) {
			int choice1 = 0;
			
			boolean correctChoice1 = false;
			while(!correctChoice1) {
				try {
					if(library.hasMembers()) {
						System.out.println("Choose the following:");
						System.out.println("1. Create account\n2. Login as member/admin\n3. Exit");
					}
					else {
						System.out.println("Choose the following:");
						System.out.println("1. Create account\n2. Login as admin\n3. Exit");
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
						MemberMenu memberMenu = new MemberMenu(library, scanner, currentMember);
						memberMenu.memberMenu();
					}
					else if(currentAdmin != null) {
						adminMenu.adminMenu();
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
		String membership;
		while(true) {
		    System.out.println("Enter membership you want(normal - $5 | premium - $10):");
		    membership = scanner.next();
		    if(membership.trim().equalsIgnoreCase("normal") || membership.trim().equalsIgnoreCase("premium")) {
		        break;
		    }
		    System.out.println("Invalid membership! Please enter 'normal' or 'premium'");
		}
		library.addMember(username, email, password, membership);
		
	}
	
	public void login() {
		
		int choice2 = 0;
		
		boolean correctChoice2 = false;
		while(!correctChoice2) {
			try {
				
				if(library.hasMembers()) {
					System.out.println("1. Login as admin\n2. Login as member");
				}
				else {
					System.out.println("1. Login as admin");
				}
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
			    else {
			    	System.out.println("Incorrect Password!");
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
			    else {
			    	System.out.println("Incorrect Password!");
			    }
			}
			break;
		}
	}
	
}
