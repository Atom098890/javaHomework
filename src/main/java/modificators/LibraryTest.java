package modificators;

public class LibraryTest {
    void print() {
        Library bookOne = new Library();
        bookOne.author = "BookOne";
        bookOne.category = "BookOne";
        bookOne.year = 1999;

        String title = bookOne.getBookTitle();
        System.out.println("Title: " + title);
        // String bookTitle = bookOne.bookTitle; // has private access
        System.out.println("Author: " + bookOne.author);
        System.out.println("Category: " + bookOne.category);
        System.out.println("Year: " + bookOne.year);
    }
}
