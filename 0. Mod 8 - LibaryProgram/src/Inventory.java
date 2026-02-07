import java.util.ArrayList;

public class Inventory {
	private ArrayList<Book> mainInventory;
	private ArrayList<Book> borrowedBooks;
	
	public Inventory() {
		mainInventory = new ArrayList<>();
		borrowedBooks = new ArrayList<>();
	}
	
	public void addBook(Book book) {
		mainInventory.add(book);
	}
	
	public boolean borrowBook(int id) {
		for (Book book : mainInventory) {
			if(book.getID() == id) {
				borrowedBooks.add(book);
				mainInventory.remove(book);
				return true;
			}
		}
		return false;
	}
	
	public boolean returnBook(int id) {
		for (Book book : borrowedBooks) {
			if (book.getID() == id) {
				mainInventory.add(book);
                borrowedBooks.remove(book);
				return true;
			}
		}
		return false;
	}
	
	public void printAll() {		
		if (!mainInventory.isEmpty()) {
			for (Book book : mainInventory) {
				book.printBookInfo();
			}
		}
	}
	
	
	public void searchByTitle(String title) {
		boolean found = false;
		for (Book book : mainInventory) {
			if (book.getTitle().toLowerCase().contains(title.toLowerCase())) {
				book.printBookInfo();
				found = true;
			}
			
		}
		if (found == false) {
			System.out.println("Book not found by that title");
		}
	}
	
}
