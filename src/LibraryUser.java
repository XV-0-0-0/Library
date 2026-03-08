import java.util.ArrayList;
import java.util.List;

public abstract class LibraryUser {
    protected String name;
    protected String userID;
    protected int borrowedBooks;
    protected List<String> bookTitles;

    public LibraryUser(String name, String userID) {
        this.borrowedBooks = 0;
        this.name = name;
        this.userID = userID;
        this.bookTitles = new ArrayList<>();
    }

    public abstract void borrowBook(String bookName);

    public void returnBook(String bookName) {
        if (bookTitles.remove(bookName)) {
            borrowedBooks--;
            System.out.println("Book returned: " + bookName);
        } else {
            System.out.println("Error: " + bookName);
        }
    }
}