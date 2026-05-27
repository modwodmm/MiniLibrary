import java.util.HashMap;
import java.time.LocalDate;
import java.util.Map;

public class Member {

	private String username;
	private String email;
	private String password;
	private String membership;
	private HashMap<Book, LocalDate> borrowedBooks = new HashMap<>();
	private String id;
	
	public Member(String username, String email, String password, String membership, String id) {
		
		this.username = username;
		this.email = email;
		this.password = password;
		this.membership = membership;
		this.id = id;
	}
	
	public String getUsername() {
		return this.username;
	}
	
	public String getEmail() {
		return this.email;
	}
	
	public String getPassword() {
		return this.password;
	}
	
	public String getMembership() {
		return this.membership;
	}

	public HashMap<Book, LocalDate> getBorrowedBooks(){
		return borrowedBooks;
	}

	public void showBorrowedBooks() {
	    for(Map.Entry<Book, LocalDate> entry : borrowedBooks.entrySet()) {
	        System.out.println(entry.getKey() + " | Due: " + entry.getValue());
	    }
	}
	
	public String getId() {
		return this.id;
	}
	
	public void borrowBook(Book book, LocalDate dueDate) {
		borrowedBooks.put(book, dueDate);
	}
	
	public void returnBook(Book book) {
		borrowedBooks.remove(book);
	}
	
	public boolean canBorrow() {
	    if(membership.equalsIgnoreCase("premium")) return borrowedBooks.size() < 5;
	    return borrowedBooks.size() < 2; // normal
	}
	
	@Override
	public String toString() {
		return this.username + " | " + this.membership + " | " + this.borrowedBooks;
	}
	
}
