public class Student extends LibraryUser {
    public Student(String name, String userID) {
        super(name, userID);
    }

    @Override
    public void borrowBook(String bookName) {
        if (borrowedBooks < 3) {
            borrowedBooks++;
            bookTitles.add(bookName);
            String lastBook = bookTitles.get(bookTitles.size() - 1);
            System.out.println("Approved: "+(lastBook)+"\nYou can still receive: " + (3 - borrowedBooks) + " books");
        } else {
            System.out.println("Declined. You have reached your book limit");
        }
    }
}