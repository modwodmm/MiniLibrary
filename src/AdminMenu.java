import java.util.Scanner;
import java.util.InputMismatchException;

public class AdminMenu {
	
	private boolean inAM = true;
	private Scanner scanner;
	private Library library;

	public AdminMenu(Scanner scanner, Library library) {
		
		this.scanner = scanner;
		this.library = library;
		
	}
	
	public void adminMenu() {
		while(inAM) {
			
				boolean correctInput = false;
				int choice = 0;
				while(!correctInput) {
					try {
						System.out.println("Choose one of the following");
						System.out.println("1. Add book\n2. Remove book\n3. Remove member\n4. View books\n5. View members\n6. Exit");
						choice = scanner.nextInt();
						correctInput = true;
					}
					catch(InputMismatchException e) {
						System.out.println("Please enter a valid choice!");
						scanner.nextLine();
					}
				}
				switch(choice) {
				case 1:
					System.out.println("Enter the name of the book:");
					String name = scanner.next();
					System.out.println("Enter the author of the book:");
					String author = scanner.next();
					System.out.println("Enter the year the book was written:");
					int year = scanner.nextInt();
					System.out.println("Enter the genre of the book:");
					String genre = scanner.next();
					System.out.println("Enter the total copies in the library:");
					int totalCopies = scanner.nextInt();
					System.out.println("Enter the id of the book:");
					String id = scanner.next();
					library.addBook(name, author, year, genre, totalCopies, id);
					break;
				case 2:
					System.out.println("Enter the id of the book:");
					String bookId = scanner.next();
					library.removeBook(bookId);
					break;
				case 3:
					System.out.println("Enter the id of the member:");
					String memberId = scanner.next();
					library.removeMember(memberId);
					break;
				case 4:
					library.showBooks();
					break;
				case 5:
					library.showMembers();
					break;
				case 6:
					inAM = false;
					break;
			}
		}
	}
	
}
