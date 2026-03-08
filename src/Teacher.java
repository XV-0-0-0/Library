public class Teacher extends LibraryUser{
    public Teacher(String name, String userID) {
        super(name, userID);
        this.borrowedBooks = 0;
    }
    @Override
    public void borrowBook(String bookName) {
        if (borrowedBooks < 5) {
            borrowedBooks++;
            System.out.println("Approved. You can still receive: " + (5 - borrowedBooks) + " books");
        } else {
            System.out.println("Declined. You have reached your book limit");
        }
    }
}
