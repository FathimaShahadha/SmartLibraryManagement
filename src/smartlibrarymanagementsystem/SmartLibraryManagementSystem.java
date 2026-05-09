package smartlibrarymanagementsystem;

import java.time.LocalDate;
import java.time.temporal.ChronoUnit;
import java.util.Scanner;

// Main class that runs the Smart Library Management System
public class SmartLibraryManagementSystem {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        // Initialize services
        K2557703_LibraryService service = new K2557703_LibraryService();
        K2557703_CommandExecutor executor = new K2557703_CommandExecutor();

        // Load sample data for testing
        K2557703_Database.loadSampleData(service);

        // Welcome message
        System.out.println("==================================");
        System.out.println("   SMART LIBRARY MANAGEMENT");
        System.out.println("==================================");

        // Main program loop
        while (true) {

            // Prompt for User ID
            System.out.print("\nEnter User ID (or EXIT): ");
            String uid = sc.nextLine();

            if (uid.equalsIgnoreCase("EXIT")) {
                System.out.println("Goodbye.");
                break;  // Exit program
            }

            // Prompt for password
            System.out.print("Enter Password: ");
            String pass = sc.nextLine();

            // Check if admin login
            if (uid.equals("lib1") && pass.equals("lib123")) {
                librarianMenu(sc, service, executor);  // Show librarian menu
                continue;  // Skip to the next iteration (back to main menu)
            }

            // Check if user is valid
            K2557703_User user = service.getUserRepo().findById(uid);

            if (user == null) {
                System.out.println("Invalid User ID.");
                continue;  // Retry if invalid user
            }

            // Show member menu for valid users
            memberMenu(sc, service, user, executor);
        }

        sc.close();  // Close the scanner resource
    }

    // ================================
    // LIBRARIAN MENU
    // ================================
    private static void librarianMenu(Scanner sc, K2557703_LibraryService service, K2557703_CommandExecutor executor) {

        while (true) {

            // Display librarian menu options
            System.out.println("\n=== LIBRARIAN MENU ===");
            System.out.println("1.  Add Book");
            System.out.println("2.  Remove Book");
            System.out.println("3.  Update Book");
            System.out.println("4.  Add User");
            System.out.println("5.  Remove User");
            System.out.println("6.  View All Books");
            System.out.println("7.  View All Users");
            System.out.println("8.  View All Reservations");
            System.out.println("9.  View All Borrow Records");
            System.out.println("10. Reports");
            System.out.println("11. Undo Last");
            System.out.println("12. Back");
            System.out.print("Choose the option: ");

            // Get librarian's choice
            String opt = sc.nextLine();

            switch (opt) {

                case "1": // Add book functionality
                    // Collect book details from the librarian
                    System.out.print("Book ID: ");
                    String bookId = sc.nextLine();

                    System.out.print("Title: ");
                    String title = sc.nextLine();

                    System.out.print("Author: ");
                    String author = sc.nextLine();

                    System.out.print("ISBN: ");
                    String isbn = sc.nextLine();

                    // Create a new book using the builder pattern
                    K2557703_Book book = new K2557703_Book.BookBuilder(bookId, title)
                        .setAuthor(author)
                        .setISBN(isbn)
                        .build();

                    // Call the addBook method and pass the book object
                    service.addBook(book);  // Add book to system
                    break;

                case "2":  // Remove book
                    System.out.print("Book ID: ");
                    String remB = sc.nextLine();
                    service.removeBook(remB);  // Remove the book by ID
                    break;

                case "3":  // Update book
                     System.out.print("Enter Book ID to update: ");
                     String bookIdToUpdate = sc.nextLine();
                     service.updateBook(bookIdToUpdate, sc);  // Call method to update the book
                     break;    

                case "4":  // Register a new user
                    service.registerNewUser(sc);
                    break;

                case "5":  // Remove user
                    System.out.print("User ID: ");
                    String remU = sc.nextLine();
                    service.removeUser(remU);  // Remove user by ID
                    break;

                case "6":  // View all books
                    service.viewAllBooks();  // Show all books in the system
                    break;

                case "7":  // View all users
                    service.showAllUsers();  // Show all users in the system
                    break;

                case "8":  // View all reservations
                    service.showAllReservations();  // Show all reservations in the system
                    break;

                case "9":  // View all borrow records
                    service.showAllBorrowRecords();  // Show all borrow records
                    break;

                case "10":  // Reports
                    librarianReports(service);  // Generate reports for the librarian
                    break;

                case "11":  // Undo the last action
                    executor.undoLast();  // Undo the last command
                    break;

                case "12":  // Back to previous menu
                    return;

                default:
                    System.out.println("Invalid.");
            }
        }
    }

    // ================================
    // MEMBER MENU
    // ================================
    private static void memberMenu(Scanner sc, K2557703_LibraryService service, K2557703_User user, K2557703_CommandExecutor executor) {

        while (true) {

            // Display member menu
            System.out.println("\n=== MEMBER MENU (" + user.getName() + ") ===");
            System.out.println("1. Borrow Book");
            System.out.println("2. Return Book");
            System.out.println("3. Reserve Book");
            System.out.println("4. View My Reservations");
            System.out.println("5. View My Borrowed Books");
            System.out.println("6. View My Fines");
            System.out.println("7. View My Notifications");
            System.out.println("8. Undo Last");
            System.out.println("9. Back");
            System.out.print("Choose the option: ");

            String opt = sc.nextLine();

            switch (opt) {
                case "1":  // Borrow book
                    String borrowId = service.selectBookByCategory(sc);
                    if (borrowId != null) {
                        executor.executeCommand(new K2557703_BorrowCommand(service, user.getUserId(), borrowId));
                    }
                    break;

                case "2":
                System.out.println("\n=== Return Book ===");
                System.out.print("Enter Book ID to return: ");
                String bookId = sc.nextLine();
                service.returnBook(bookId);
                break;


                case "3":  // Reserve book
                    String reserveId = service.selectBookByCategory(sc);
                    if (reserveId != null) {
                        executor.executeCommand(new K2557703_ReserveCommand(service, user.getUserId(), reserveId));
                    }
                    break;
                case "4":  // View reservations
                    service.showReservationsForUser(user.getUserId());
                    break;

                case "5":  // View borrowed books
                    service.showBorrowedBooksHistory(user.getUserId());
                    break;

                case "6":  // View fines
                    service.showUserFines(user.getUserId());
                    break;

                case "7":  // View notifications
                    user.viewNotifications();
                    break;

                case "8":  // Undo last action
                    executor.undoLast();
                    break;

                case "9":  // Back to main menu
                    return;

                default:
                    System.out.println("Invalid.");
            }
        }
    }


    // REPORTS 
    private static void librarianReports(K2557703_LibraryService service) {
        // Create the report service and pass the necessary repositories
        K2557703_ReportService report = new K2557703_ReportService(
            service.getBookRepo(),
            service.getUserRepo(),
            service.getRecordRepo()
        );

        // Print the header for reports
        System.out.println("\n=== REPORTS ===");
        System.out.println("-------------------------------");

        // Most Borrowed Books Report
        System.out.println("Most Borrowed Books:");
        System.out.println("----------------------------------------------------------------------------------------------------------------------------");

        // Print the headers for the most borrowed books
        System.out.printf("%-15s %-50s %-15s %-15s\n", "Book ID", "Title", "Availability", "Borrowed");

        // Fetch books and display the details
        for (K2557703_Book book : service.getBookRepo().getAllBooks()) {
            int borrowCount = book.getBorrowCount();  // Assuming you have a method to get borrow count
            System.out.printf("%-15s %-50s %-15s %-15d\n", book.getBookId(), book.getTitle(), book.getAvailabilityStatus(), borrowCount);
        }

        System.out.println("----------------------------------------------------------------------------------------------------------------------------");

        // Active Borrowers Report
        System.out.println("\nActive Borrowers:");
        System.out.println("----------------------------------------------------------------------------------------------------------------------------");

        // Print headers for active borrowers
        System.out.printf("%-15s %-20s %-15s\n", "User ID", "Name", "Books Borrowed");

        // Fetch active borrowers
        for (K2557703_User user : service.getUserRepo().getAllUsers()) {
            System.out.printf("%-15s %-20s %-15d\n", user.getUserId(), user.getName(), user.getBorrowedBooks().size());
        }

        System.out.println("----------------------------------------------------------------------------------------------------------------------------");

        // Overdue Books Report
        System.out.println("\nOverdue Books:");
        System.out.println("----------------------------------------------------------------------------------------------------------------------------");

        // Print headers for overdue books
        System.out.printf("%-20s %-50s %-20s %-15s %-15s\n", "Borrow Record ID", "Book Title", "User", "Due Date", "Overdue Days");

        // Fetch and display overdue books
        for (K2557703_BorrowRecord record : service.getRecordRepo().getAllRecords()) {
            if (record.isOverdue()) {  // Assuming you have a method to check if it's overdue
                long overdueDays = ChronoUnit.DAYS.between(record.getDueDate(), LocalDate.now());
                System.out.printf("%-20s %-50s %-20s %-15s %-15d\n", 
                                  record.getTransactionId(), 
                                  record.getBook().getTitle(), 
                                  record.getUser().getName(),
                                  record.getDueDate(), 
                                  overdueDays);
            }
        }

        System.out.println("----------------------------------------------------------------------------------------------------------------------------");
    }
}
