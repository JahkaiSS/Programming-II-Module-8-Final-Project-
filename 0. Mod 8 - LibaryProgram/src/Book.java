public class Book {
	private int id;
	private String title;
	private String author;
	private String isbn;
	private int pageCount;
	
	public Book() {} 
	
	public Book(int id, String title, String author, String isbn, int pageCount) {
		this.id = id;
		this.title = title;
		this.author = author;
		this.isbn = isbn;
		this.pageCount = pageCount;
	}
	
	public int getID() {
		return id;
	}
	
	public String getTitle() {
		return title;
	}
	
	public String getAuthor() {
		return author;
	}

	public String getISBN() {
		return isbn;
	}
	
	public int getPageCount() {
		return pageCount;
	}
	
	public void setID(int id) {
		this.id = id;
	}
	
	public void setTitle(String title) {
		this.title = title;
	}
	
	public void setAuthor(String author) {
		this.author = author;
	}
	
	public void setISBN(String isbn) {
		this.isbn = isbn;
	}

	public void setPageCount(int pageCount) {
		this.pageCount = pageCount;
	}
	
	public void printBookInfo() {
		// data order on my local library 
		// website
		// title str
		// isbn str
		// author str
		// id int
		// page count int
		System.out.printf("Title: %s\nISBN: %s\nBy: %s\n", title, isbn, author);
		System.out.printf("ID: %d\nBook Length: %d pages\n", id, pageCount);
	}
}



