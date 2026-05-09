package smartlibrarymanagementsystem;

import java.time.LocalDate;

// This class is responsible for loading sample data into the system
public class K2557703_Database {

    // Simple method to load sample data into the library system
    public static void loadSampleData(K2557703_LibraryService service) {

        // -------------------------
        // Sample Books
        // -------------------------
        // Create sample books with book details
        K2557703_Book b1 = new K2557703_Book.BookBuilder("B1", "Clean Code")
                .setAuthor("Robert C. Martin")
                .setCategory("Programming")
                .setISBN("9780132350884")
                .build();

        K2557703_Book b2 = new K2557703_Book.BookBuilder("B2", "Data Communications and Networking")
                .setAuthor("Behrouz A. Forouzan")
                .setCategory("Networking")
                .setISBN("9781260598032")
                .build();

        K2557703_Book b3 = new K2557703_Book.BookBuilder("B3", "Database System Concepts")
                .setAuthor("Abraham Silberschatz")
                .setCategory("Computer Science")
                .setISBN("9781260084504")
                .build();

        K2557703_Book b4 = new K2557703_Book.BookBuilder("B4", "Artificial Intelligence, A Modern Approach")
                .setAuthor("Stuart Russell")
                .setCategory("Artificial Intelligence")
                .setISBN("9780134610993")
                .build();

        K2557703_Book b5 = new K2557703_Book.BookBuilder("B5", "Psychology")
                .setAuthor("David G. Myers")
                .setCategory("Psychology")
                .setISBN("9781319132101")
                .build();

        K2557703_Book b6 = new K2557703_Book.BookBuilder("B6", "Principles of Economics")
                .setAuthor("N. Gregory Mankiw")
                .setCategory("Economics")
                .setISBN("6666")
                .build();

        // Add sample books to the service's book repository
        service.getBookRepo().addBook(b1);
        service.getBookRepo().addBook(b2);
        service.getBookRepo().addBook(b3);
        service.getBookRepo().addBook(b4);
        service.getBookRepo().addBook(b5);
        service.getBookRepo().addBook(b6);

        // -------------------------
        // Sample Users
        // -------------------------
        // Create sample users with their details and membership type
        K2557703_User u1 = new K2557703_User(
                "U01", "Shahadha", "sha1@gmail.com", "07712251234", "Wellawatte", "sha", new K2557703_StudentMembership());

        K2557703_User u2 = new K2557703_User(
                "U02", "Theekshi", "theekshirg56@gmail.com", "0753214554", "Kandy", "theekshi09?", new K2557703_FacultyMembership());

        K2557703_User u3 = new K2557703_User(
                "U03", "Ahmad", "ahmadha12@yahoo.com", "0719876643", "Dehiwala", "ah@gf", new K2557703_GuestMembership());

        // -------------------------
        // Sample Librarian
        // -------------------------
        // Create a sample librarian with their details and membership type
        K2557703_Librarian lib = new K2557703_Librarian(
                "L01", "Admin User", "admin@uni.com", "077654345", "Library Office", "lib123",
                new K2557703_FacultyMembership(), "EMP101", "Head Librarian");

        // Add users and librarian to the library service
        service.addUser(u1);
        service.addUser(u2);
        service.addUser(u3);
        service.addUser(lib);

        // -------------------------
        // Sample Borrow Records
        // -------------------------
        // Create borrow records with due dates and borrow dates
        K2557703_BorrowRecord record1 = new K2557703_BorrowRecord("R1", u1, b1, LocalDate.of(2025, 10, 1), LocalDate.of(2025, 10, 10)); // Overdue
        K2557703_BorrowRecord record2 = new K2557703_BorrowRecord("R2", u1, b2, LocalDate.of(2025, 10, 5), LocalDate.of(2025, 10, 15)); // Overdue

        // Add borrow records to the service's record repository
        service.getRecordRepo().addRecord(record1);
        service.getRecordRepo().addRecord(record2);

        // -------------------------
        // Sample Notifications
        // -------------------------
        // Subscribe users to notifications
        service.getNotificationService().subscribe(u1);
        service.getNotificationService().subscribe(u2);
        service.getNotificationService().subscribe(u3);

        // Send notifications about overdue books and reserved books
        service.getNotificationService().notifyUser(u1.getUserId(), "Your borrowed book 'Clean Code' is overdue!");
        service.getNotificationService().notifyUser(u2.getUserId(), "Your reserved book 'Database System Concepts' is now available.");
        service.getNotificationService().notifyUser(u3.getUserId(), "Your borrowed book 'Principles of Economics' is overdue!");

        System.out.println("Sample data loaded.");
    }
}
