public class Book {

	private String name;
	private String author;
	private int year;
	private String genre;
	private int totalCopies;
	private int availableCopies;
	private String id;
	
	public Book(String name, String author, int year, String genre, int totalCopies, String id) {
		
		this.name = name;
		this.author = author;
		this.year = year;
		this.genre = genre;
		this.totalCopies = totalCopies;
		this.id = id;
		this.availableCopies = totalCopies;
		
	}
	
	public String getName() {
		return this.name;
	}
	
	public String getAuthor() {
		return this.author;
	}
	
	public int getYear() {
		return this.year;
	}
	
	public String getGenre() {
		return this.genre;
	}
	
	public String getId() {
		return this.id;
	}
	
	public int getTotalCopies() {
	    return this.totalCopies;
	}

	public int getAvailableCopies() {
	    return this.availableCopies;
	}
	
	public boolean returnBook() {
		
		if(availableCopies == totalCopies) {
			System.out.println("You cannot return this book!");
			return false;
		}
		
		availableCopies++;
		return true;
		
	}
	
	public boolean borrowBook() {
		
		if(availableCopies == 0) {
			System.out.println("You cannot borrow this book!");
			return false;
		}
		
		availableCopies--;
		return true;
		
	}
	
	@Override
	public String toString() {
		return this.id + " | " + this.name + " | " + this.author + " | " + this.genre + " | " + this.year + " | " + this.availableCopies;
	}
	
}
