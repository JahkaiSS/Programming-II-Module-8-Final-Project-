import java.util.Scanner;
public class LibraryProgram {

	public static void main(String[] args) {
		Inventory inventory = new Inventory();
		Scanner scanner = new Scanner(System.in);
		int userChoice = 0;
		
		String menu = "Library Program Menu\n1 -> add book\n2 -> borrow book\n3 -> return book\n4 -> search by title\n5 -> print all books\n6 -> Exit";
		
		while (true) {
			System.out.println(menu);
			try {
				userChoice = Integer.parseInt(scanner.nextLine());
				
				if (userChoice == 1) {
					System.out.println("add book selected");
					
					System.out.println("Enter your book details below");
					
					System.out.print("ID: ");
					int id = Integer.parseInt(scanner.nextLine());
					
					System.out.print("Title: ");
					String title = scanner.nextLine();
					
					System.out.print("Author: ");
					String author = scanner.nextLine();
					
					System.out.print("ISBN: ");
					String isbn = scanner.nextLine();
					
					System.out.print("Total Page Count: ");
					int pageCount = Integer.parseInt(scanner.nextLine());
					
					Book book = new Book(id, title, author, isbn, pageCount);
					inventory.addBook(book);
					System.out.println(title + " added successfully!");
					
				} else if (userChoice == 2) {
					System.out.println("borrow book selected");
					
					System.out.print("Enter the ID of the book you want to borrow: ");
					int borrowingID = Integer.parseInt(scanner.nextLine());
					
					if (!inventory.borrowBook(borrowingID)) {
						System.out.println("Book borrow attempt failed");
					} else {
						System.out.println("Book borrowed successfully!");
					}
					
					
				} else if (userChoice == 3) {
					System.out.println("return a book selected");
					System.out.print("Enter the ID of the book you want to return: ");
					int returnID = Integer.parseInt(scanner.nextLine());
					
					if (!inventory.returnBook(returnID)) {
						System.out.println("Book not found in borrowed books list");
					} else {
						System.out.println("Book returned!");
					}
				} else if (userChoice == 4) {
					System.out.println("search by title selected");
					
					System.out.print("Enter the partial or full book title: ");
					String searchTitle = scanner.nextLine();
					
					inventory.searchByTitle(searchTitle);
					
				} else if (userChoice == 5) {
					inventory.printAll();
				} else if (userChoice == 6) {
					System.out.println("Thanks for using library program!");
					break;
				}
				
				
			}
			catch (NumberFormatException e) {
				System.out.println("Error. Whole numbers are required for ID");
			}
		}
		scanner.close();

	}

}
