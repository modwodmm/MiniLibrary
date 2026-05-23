public class Admin {
	
	private String username;
	private String password;
	private String id;
	
	private Library library;
	
	public Admin(String username, String password, String id, Library library) {
		this.username = username;
		this.password = password;
		this.id = id;
		this.library = library;
	}
	
	public String getUsername() {
		return this.username;
	}
	
	public String getPassword() {
		return this.password;
	}
	
	public String getId() {
		return this.id;
	}
	
	public void addBook(String name, String author, int year, String genre, int totalCopies, String id) {
		Book book = new Book(name, author, year, genre, totalCopies, id);
		library.books.put(id, book);
	}
	
	public void removeBook(String bookId) {
		library.books.remove(bookId);
	}
	
	public void removeMember(String memberId) {
		library.members.remove(memberId);
	}
	
	@Override
	public String toString() {
		return this.username + " | " + this.id;
	}

}
