import java.util.HashMap;

public class Library {
	
	private int memberCount = 0;
	
	private HashMap<String, Book> books = new HashMap<>();
	private HashMap<String, Member> members = new HashMap<>();
	private HashMap<String, Admin> admins = new HashMap<>();
	
	public Library() {
		
		books.put("B001", new Book("Pride and Prejudice", "Jane Austen", 1813, "Romance", 15, "B001"));
		books.put("B002", new Book("The Hobbit", "J.R.R. Tolkien", 1937, "Fantasy", 16, "B002"));
		books.put("B003", new Book("The Great Gatsby", "F. Scott Fitzgerald", 1925, "Tragedy", 18, "B003"));
		
		admins.put("admin1", new Admin("Me", "boomshakalaka", "admin1"));
	    admins.put("admin2", new Admin("AnotherMe", "justboom", "admin2"));
	    admins.put("admin3", new Admin("ThirdMe", "notshakalaka", "admin3"));
		
	}
	
	public Book searchId(String enteredId) {
		
		Book book = books.get(enteredId);
		if(book == null) {
			System.out.println("Book with this id does not exist!");
			return null;
		}
		else {
			System.out.println(book);
			return book;
		}
		
	}
	
	public Book searchName(String enteredName) {
		
		for(Book book : books.values()) {
			if(book.getName().trim().equalsIgnoreCase(enteredName)) {
				System.out.println(book);
				return book;
			}
		}
		System.out.println("No book found with this name!");
		return null;
	}
	
	public Book searchAuthor(String enteredAuthor) {
		
		for(Book book : books.values()) {
			if(book.getAuthor().trim().equalsIgnoreCase(enteredAuthor)){
				System.out.println(book);
				return book;
			}
		}
		System.out.println("No book found from this author!");
		return null;
	}
	
	public Book searchGenre(String enteredGenre) {
		
		for(Book book : books.values()) {
			if(book.getGenre().trim().equalsIgnoreCase(enteredGenre)) {
				System.out.println(book);
				return book;
			}
		}
		System.out.println("No book found from this genre!");
		return null;
	}
	
	public Book searchYear(int enteredYear) {
		
		for(Book book : books.values()) {
			if(book.getYear() == enteredYear) {
				System.out.println(book);
				return book;
			}
		}
        System.out.println("No book found with this release year!");
		return null;
	}
	
	public void showBooks() {
		
		for(Book book : books.values()) {
			System.out.println(book);
		}
		
	}
	
    public void showMembers() {
		
		for(Member member : members.values()) {
			System.out.println(member);
		}
		
	}
	
	public void addMember(String name, String email, String password, String membership) {
		
		memberCount++;
		String id = "M" + memberCount;
		Member member = new Member(name, email, password, membership, id);
		members.put(id, member);
		
	}
	
	public void addAdmin(String name, String password, String id) {
		
		Admin admin = new Admin(name, password, id);
		admins.put(id, admin);
		
	}
	
	public Member checkMember(String enteredName) {
		
		for(Member member : members.values()) {
			if(member.getUsername().trim().equalsIgnoreCase(enteredName)) {
				return member;
			}
		}
		return null;
	}
	
	public Admin checkAdmin(String enteredAdmin) {
		
		for(Admin admin: admins.values()) {
			if(admin.getUsername().trim().equalsIgnoreCase(enteredAdmin)) {
				return admin;
			}
		}
		return null;
	}
	
	public void addBook(String name, String author, int year, String genre, int totalCopies, String id) {
		Book book = new Book(name, author, year, genre, totalCopies, id);
		books.put(id, book);
	}
	
	public void removeBook(String bookId) {
		books.remove(bookId);
	}
	
	public void removeMember(String memberId) {
		members.remove(memberId);
	}
	
	public boolean hasMembers() {
		return !members.isEmpty();
	}
	
}
