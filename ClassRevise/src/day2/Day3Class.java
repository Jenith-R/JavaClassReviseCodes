package day2;

import day3.LibraryBooks;
import day3.LibraryOffice;

public class Day3Class {
	private void libraryadmin() {
		System.out.println("No of Books that you have selceted is 5");
	}

	public static void main(String[] args) {
		LibraryOffice L=new LibraryOffice();
		L.library();
		
		LibraryBooks Lb=new LibraryBooks();
		Lb.books();
			
		
		Day3Class D3=new Day3Class();
		D3.libraryadmin();
		
			}

}
// Access Two Class with Different Packages