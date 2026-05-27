import java.util.Scanner;
import java.util.InputMismatchException;

public class MemberMenu {
	
	boolean inMM = true;
	private Library library;
	private Scanner scanner;
	private Borrowing borrowing = new Borrowing();
	private Member currentMember;

	public MemberMenu(Library library, Scanner scanner, Member currentMember) {
		this.library = library;
		this.scanner = scanner;
		this.currentMember = currentMember;
	}
	
	public void memberMenu() {
		while(inMM) {
			boolean correctInput = false;
			int choice = 0;
			if(borrowing.notification(currentMember)){
				System.out.println("You have a book to return!");
			}
			while(!correctInput) {
				try {
					System.out.println("Choose one of the following:");
					System.out.println("1. Borrow\n2. Return\n3. View books\n4. Search books\n5. Leave");
					choice = scanner.nextInt();
					correctInput = true;
				}
				catch(InputMismatchException e) {
					System.out.println("Please enter a valid choice");
					scanner.nextLine();
				}
			}
			switch(choice) {
			case 1:
				library.showBooks();
				System.out.println("Enter the book id you want to borrow:");
				String enteredId1 = scanner.next();
				Book book1 = library.searchId(enteredId1);
				if(book1 != null) {
					borrowing.borrow(currentMember, book1);
				}
				break;
			case 2:
				currentMember.showBorrowedBooks();
				System.out.println("Enter the book id you want to return:");
				String enteredId2 = scanner.next();
				Book book2 = library.searchId(enteredId2);
				if(book2 != null) {
					borrowing.returning(currentMember, book2);
				}
				break;
			case 3:
				library.showBooks();
				break;
			case 4:
				boolean correctSearch = false;
				int choice1 = 0;
				while(!correctSearch) {
					try {
						System.out.println("Search by:\n1. Id\n2. Name\n3. Author\n4. Genre\n5. Year");
						choice1 = scanner.nextInt();
						correctSearch = true;
					}
					catch(InputMismatchException e) {
						System.out.println("Please enter a valid choice!");
						scanner.nextLine();
					}
				}
				switch(choice1) {
				case 1:
					System.out.println("Enter the id of the book:");
					String id = scanner.next();
					library.searchId(id);
					break;
				case 2:
					System.out.println("Enter the name of the book:");
					String name = scanner.next();
					library.searchName(name);
					break;
				case 3:
					System.out.println("Enter the author of the book:");
					String author = scanner.next();
					library.searchAuthor(author);
					break;
				case 4:
					System.out.println("Enter the genre of the book:");
					String genre = scanner.next();
					library.searchGenre(genre);
					break;
				case 5:
					System.out.println("Enter the year the book was written:");
					int year = scanner.nextInt();
					library.searchYear(year);
					break;
				}
				break;
			case 5:
				inMM = false;
				break;
			}
		}
	}
	
}
