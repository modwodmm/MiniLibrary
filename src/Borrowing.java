import java.time.LocalDate;

public class Borrowing {

	public Borrowing() {

	}
	
	public void borrow(Member currentMember, Book book) {
		
			if(currentMember.canBorrow() && book.borrowBook()) {
				System.out.println("You borrowed "+ book);
				LocalDate today = LocalDate.now();
				LocalDate dueDate = today.plusDays(14);
				currentMember.borrowBook(book, dueDate);
			}
			else if(!currentMember.canBorrow()) {
				System.out.println("You reached borrowing limit!");
			}
	}
	
	public void returning(Member currentMember, Book book) {
		if(book.returnBook()) {
			currentMember.returnBook(book);
		}
	}

	public boolean notification(Member currentMember){
		LocalDate today = LocalDate.now();
		for(LocalDate dueDate : currentMember.getBorrowedBooks().values()){
			if(today.equals(dueDate)){
				return true;
			}
		}
		return false;
	}

	
}
