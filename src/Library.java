import java.util.ArrayList;
import java.util.Scanner;
import java.util.Random;

public class Library {
    public static void main(String[] args) {
        LibraryUser student = new Student("Vlad", "71536");
        LibraryUser teacher = new Teacher("Mr. Omar", "20153");
//        System.out.println("Student:");
//        student.borrowBook("Java");
//        student.borrowBook("Embedded System");
//        student.borrowBook("Cloud Technologies");
//
//        student.borrowBook("Big Data");
//
//        System.out.println("Teacher:");
//        teacher.borrowBook("Software Engineering");
//        teacher.borrowBook("Statistics");
//        teacher.borrowBook("Operating Systems");
//        teacher.borrowBook("Algorithm and Complexity");
//        teacher.borrowBook("Object Oriented Programming");
        ArrayList<LibraryUser> users = new ArrayList<>();
        users.add(student);
        users.add(teacher);
        Scanner scanner = new Scanner(System.in);
        LibraryUser currentUser = null;

        boolean running = true;
        while (running) {
            System.out.println("Library System");
            if (currentUser == null) {
                System.out.println("1) Register");
                System.out.println("2) Login");
                System.out.println("3) Exit");
                System.out.print("Choose option: ");
                int choice = scanner.nextInt();
                scanner.nextLine();

                switch (choice) {
                    case 1:
                        System.out.print("\nSelect Role: \n1) Student; \n2) Teacher);\n");
                        int type = scanner.nextInt();
                        scanner.nextLine();
                        System.out.print("Enter your Name: ");
                        String name = scanner.nextLine();
                        String generatedId = generateID(users);
                        if (type == 1) {
                            users.add(new Student(name, generatedId));
                            System.out.println("Student account created");
                            System.out.println("Your name is " + name + " \nYour ID is " + generatedId);
                        }
                        else if (type == 2)
                        {
                            users.add(new Teacher(name, generatedId));
                            System.out.println("Teacher account created!");
                        }
                        else {
                            System.out.println("Invalid Input");
                        }
                        break;
                    case 2:
                        System.out.print("Enter your ID: ");
                        String idInput = scanner.nextLine();
                        for (LibraryUser u : users) {
                            if (u.userID.equals(idInput)) {
                                currentUser = u;
                                break;
                            }
                        }
                        if (currentUser == null) System.out.println("User not found!");
                        break;
                    case 3:
                        running = false;
                        break;
                }
            }
            else{
                System.out.println("\nWelcome: " + currentUser.name);
                System.out.println("1) Borrow a Book");
                System.out.println("2) Return a Book");
                System.out.println("3) Logout");
                System.out.print("Choose option: ");
                int action = scanner.nextInt();
                scanner.nextLine();

                switch (action) {
                    case 1:
                        System.out.print("Enter Book title: ");
                        currentUser.borrowBook(scanner.nextLine());
                        break;
                    case 2:
                        System.out.print("Enter book title to return: ");
                        currentUser.returnBook(scanner.nextLine());
                        break;
                    case 3:
                        currentUser = null;
                        System.out.println("Logged out");
                        break;
                }
            }
        }
        scanner.close();
    }

    public static String generateID(ArrayList<LibraryUser> users) {
        Random rnd = new Random();
        String newId;

        while (true) {
            newId = String.valueOf(rnd.nextInt(90000));

            boolean isTaken = false;
            for (LibraryUser q : users) {
                if (q.userID.equals(newId)) {
                    isTaken = true;
                    break;
                }
            }
            if (!isTaken) return newId;
        }
    }
}