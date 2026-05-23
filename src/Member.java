
public class Member {

	private String username;
	private String email;
	private String password;
	private String membership;
	private int borrowedBooks;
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
	
	public int getBorrowedBooks() {
		return this.borrowedBooks;
	}
	
	public String getId() {
		return this.id;
	}
	
	public void borrowBook() {
		borrowedBooks++;
	}
	
	public void returnBook() {
		borrowedBooks-- ;
	}
	
	public boolean canBorrowPremium() {
		
		boolean canBorrow = false;
		
		if(borrowedBooks < 5) {
			canBorrow = true;
			return canBorrow;
		}
		return canBorrow;
	}
	
	public boolean canBorrowNormal() {
		
		boolean canBorrow = false;
		
		if(borrowedBooks < 2) {
			canBorrow = true;
			return canBorrow;
		}
		return canBorrow;
	}
	
	
	@Override
	public String toString() {
		return this.username + " | " + this.membership + " | " + this.borrowedBooks;
	}
	
}
