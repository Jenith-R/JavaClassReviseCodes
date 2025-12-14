package day3;

public class LibraryBooks {
	public void books() {
		System.out.println("Select the Books that you need");
	}

	public static void main(String[] args) {
		
		LibraryOffice Lb=new LibraryOffice();
		Lb.library();
		
		LibraryBooks B=new LibraryBooks();
		B.books();
	}

}
// Two Class creation and access in same package