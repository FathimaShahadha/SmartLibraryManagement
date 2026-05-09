package smartlibrarymanagementsystem;

import java.time.LocalDate;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.UUID;
import java.util.List;  
import java.util.Scanner;
import java.util.Set;

// --------------------------------------------------------------
// This class works like the MAIN SERVICE (Manager).
// It handles all library actions in one place.
// I keep the code simple for student level.
// --------------------------------------------------------------

public class K2557703_LibraryService {

    // ------------------------------------------
    // Repositories (simple storage classes)
    // ------------------------------------------
    private K2557703_BookRepository bookRepo; // Repository for books
    private K2557703_UserRepository userRepo; // Repository for users
    private K2557703_ReservationRepository reservationRepo; // Repository for reservations
    private K2557703_BorrowRecordRepository recordRepo; // Repository for borrow records

    // Notification service (Observer Pattern)
    private K2557703_NotificationService notificationService; // Manages notifications

    // ------------------------------------------
    // Constructor
    // ------------------------------------------
    public K2557703_LibraryService() {
        this.bookRepo = new K2557703_BookRepository(); // Initialize book repository
        this.userRepo = new K2557703_UserRepository(); // Initialize user repository
        this.reservationRepo = new K2557703_ReservationRepository(); // Initialize reservation repository
        this.recordRepo = new K2557703_BorrowRecordRepository(); // Initialize borrow record repository
        this.notificationService = new K2557703_NotificationService(); // Initialize notification service
    }

    // Getters for repositories
    public K2557703_UserRepository getUserRepo() {
        return userRepo;
    }

    public K2557703_BookRepository getBookRepo() {
        return bookRepo;
    }

    public K2557703_ReservationRepository getReservationRepo() {
        return reservationRepo;
    }

    public K2557703_BorrowRecordRepository getRecordRepo() {
        return recordRepo;
    }

    // Getter for NotificationService
    public K2557703_NotificationService getNotificationService() {
        return notificationService;
    }

    // --------------------------------------------------------------
    // ADD USER
    // --------------------------------------------------------------
    public void addUser(K2557703_User user) {
        userRepo.addUser(user);  // Store the user inside repository
        notificationService.subscribe(user);  // Subscribe the user to notifications
        System.out.println("User '" + user.getName() + "' added successfully.");
    }

    // Register a new user by getting input from user
    public void registerNewUser(Scanner sc) {
        System.out.println("\n=== ADD NEW USER ===");
        System.out.print("1. User ID: ");
        String id = sc.nextLine();  // Get user ID

        System.out.print("2. Name: ");
        String name = sc.nextLine();  // Get user name

        System.out.print("3. Password: ");
        String pwd = sc.nextLine();  // Get user password

        System.out.print("4. Email: ");
        String email = sc.nextLine();  // Get user email

        System.out.print("5. Contact Number: ");
        String contact = sc.nextLine();  // Get user contact number

        System.out.print("6. Address: ");
        String address = sc.nextLine();  // Get user address

        System.out.println("\n7. Membership Type:");
        System.out.println("   1. Student");
        System.out.println("   2. Faculty");
        System.out.println("   3. Guest");
        System.out.print("> Choose type: ");
        String t = sc.nextLine();  // Choose membership type

        // Set membership type based on user choice
        K2557703_MembershipType mem;
        switch (t) {
            case "1": mem = new K2557703_StudentMembership(); break;
            case "2": mem = new K2557703_FacultyMembership(); break;
            case "3": mem = new K2557703_GuestMembership(); break;
            default:
                System.out.println("Invalid membership type!");
                return;
        }

        // Create user object and add it to repository
        K2557703_User user = new K2557703_User(
                id, name, email, contact, address, pwd, mem
        );

        this.addUser(user); // Add user to repository
    }

    // ADD BOOK
    public void addBook(K2557703_Book book) {
        // First, check if the Book ID already exists
        if (bookRepo.findById(book.getBookId()) != null) {
            System.out.println("This Book ID already exists. Please choose a different ID.");
            return;  // Exit method without adding the book
        }

        // Display available categories for the librarian to choose from
        System.out.println("=== Select Category ===");
        
        int index = 1;
        Set<String> categories = getAllCategories(); // Get all existing categories
        
        // Display the categories
        if (categories.isEmpty()) {
            System.out.println("No categories available.");
        } else {
            for (String category : categories) {
                System.out.println(index + ". " + category);
                index++;
            }
        }

        // Add the option to add a new category
        System.out.println(index + ". New Category");
        System.out.print("Choose the category number: ");
        Scanner sc = new Scanner(System.in);
        int categoryChoice = Integer.parseInt(sc.nextLine());  // Get category choice

        String category = "";

        if (categoryChoice == index) {  // Option to add a new category
            System.out.print("Enter new category name: ");
            category = sc.nextLine();  // Get new category name
        } else if (categoryChoice > 0 && categoryChoice < index) {  // Select from existing categories
            String[] categoriesArray = categories.toArray(new String[0]);
            category = categoriesArray[categoryChoice - 1];
        } else {
            System.out.println("Invalid category choice.");
            return;  // Exit if the choice is invalid
        }

        // Set the category for the book
        book.setCategory(category);

        // Add the book to the repository
        bookRepo.addBook(book);

        // Print confirmation
        System.out.println("Book added: " + book.getTitle() + " in category: " + book.getCategory());
    }

    // --------------------------------------------------------------
    // Get Book ID by letting user browse categories
    // --------------------------------------------------------------
    public String selectBookByCategory(Scanner sc) {
        System.out.println("\n=== Select Category ===");

        // Get all categories
        List<String> allCats = new ArrayList<>(getAllCategories());

        for (int i = 0; i < allCats.size(); i++) {
            System.out.println((i + 1) + ". " + allCats.get(i));
        }

        System.out.print("\nEnter category number: ");
        int catIndex = Integer.parseInt(sc.nextLine()) - 1;

        if (catIndex < 0 || catIndex >= allCats.size()) {
            System.out.println("Invalid category.");
            return null;
        }

        String category = allCats.get(catIndex);

        List<K2557703_Book> books = getBooksByCategory(category);

        if (books.isEmpty()) {
            System.out.println("No books in this category.");
            return null;
        }

        System.out.println("\n=== Books in " + category + " ===");
        for (int i = 0; i < books.size(); i++) {
            K2557703_Book b = books.get(i);
            System.out.println((i + 1) + ". " + b.getTitle() +
                    " (ID: " + b.getBookId() + ", Status: " + b.getAvailabilityStatus() + ")");
        }

        System.out.print("\nEnter book number: ");
        int bookChoice = Integer.parseInt(sc.nextLine()) - 1;

        if (bookChoice < 0 || bookChoice >= books.size()) {
            System.out.println("Invalid book choice.");
            return null;
        }

        // Return the selected Book ID
        return books.get(bookChoice).getBookId();
    }

    // BORROW A BOOK
 
    public void borrowBook(String userId, String bookId) {
        K2557703_User user = userRepo.findById(userId);
        K2557703_Book book = bookRepo.findById(bookId);

        // Basic validation
        if (user == null) {
            System.out.println("User not found.");
            return;
        }
        if (book == null) {
            System.out.println("Book not found.");
            return;
        }

        // Check if book is available
        if (!book.getAvailabilityStatus().equals("Available")) {
            System.out.println("Book is not available.");
            return;
        }

        // Check borrowing limit
        if (user.getBorrowedBooks().size() >= user.getMembershipType().getBorrowLimit()) {
            System.out.println("User has reached borrowing limit.");
            return;
        }

        // Calculate due date (membership type decides)
        LocalDate borrowDate = LocalDate.now();
        int dueDays = user.getMembershipType().getDueDays();
        LocalDate dueDate = borrowDate.plusDays(dueDays);

        String transactionId = "R" + K2557703_BorrowRecordRepository.counter;
        K2557703_BorrowRecordRepository.counter++;

        K2557703_BorrowRecord record = new K2557703_BorrowRecord(
                transactionId, user, book, borrowDate, dueDate
        );

        recordRepo.addRecord(record);
        user.getBorrowedBooks().add(record);

        // Change book status
        book.setAvailabilityStatus("Borrowed");

        System.out.println("Book borrowed successfully: " + book.getTitle());
    }

  
   // Return a book
    public void returnBook(String bookId) {

        // Find the active borrow record for this book
        K2557703_BorrowRecord record = recordRepo.findByBookId(bookId);

        // If no active record found, the book is not borrowed
        if (record == null) {
            System.out.println("No active borrow record found for this book.");
            return;
        }

        // Get the user and book linked with the borrow record
        K2557703_User user = record.getUser();
        K2557703_Book book = record.getBook();

        // Mark the record as returned
        record.setReturnDate(LocalDate.now());

        // Make the book available again
        book.setAvailabilityStatus("Available");

        // Remove record from user's borrowed list
        user.getBorrowedBooks().remove(record);

        // Remove record from repository
        recordRepo.removeRecord(record.getTransactionId());

        System.out.println("Book returned successfully.");
    }



    // RESERVE A BOOK
public String reserveBook(String userId, String bookId) {
    // Get user and book
    K2557703_User user = userRepo.findById(userId);
    K2557703_Book book = bookRepo.findById(bookId);

    if (user == null || book == null) {
        System.out.println("User or book not found.");
        return null;
    }

    // Create reservation
    K2557703_Reservation reservation = reservationRepo.createReservation(user, book);

    System.out.println("Book reserved: " + book.getTitle());

    // Return reservation ID
    return reservation.getReservationId();
}


    // --------------------------------------------------------------
    // CANCEL RESERVATION
    // --------------------------------------------------------------
    public void cancelReservation(String reservationId) {
        // Try to find reservation
        for (K2557703_Reservation r : reservationRepo.getAllReservations()) {
            if (r.getReservationId().equals(reservationId)) {
                reservationRepo.cancelReservation(reservationId); // Repo already has this
                System.out.println("Reservation cancelled: " + reservationId);
                return;
            }
        }
        System.out.println("Reservation not found: " + reservationId);
    }

    // Show all fines for a user
    public void showUserFines(String userId) {
        K2557703_User user = userRepo.findById(userId);
        if (user == null) {
            System.out.println("User not found.");
            return;
        }
        int totalFine = 0;

        System.out.println("\n=== Fines for User: " + userId + " ===");
        System.out.println("--------------------------------------------");

        boolean hasOverdueBooks = false; // check if any overdue books exist

        for (K2557703_BorrowRecord record : recordRepo.getAllRecords()) {
            if (!record.getUser().getUserId().equals(userId)) continue;
            if (record.getReturnDate() != null) continue; // Already returned

            if (record.isOverdue()) {
                hasOverdueBooks = true;

                // Calculate overdue days using ChronoUnit.DAYS for accurate calculation
                int days = java.time.Period.between(record.getDueDate(), java.time.LocalDate.now()).getDays();
                double finePerDay = user.getMembershipType().getFineRate();
                double fine = days * finePerDay;
                // Print the details for each overdue book
                System.out.println("\nBook Title: " + record.getBook().getTitle());
                System.out.println("Overdue Days: " + days);
                System.out.println("Fine: " + fine);
                System.out.println("--------------------------------------------");
               
                totalFine += fine;  // Add the fine to the total fine
            }
        }
        if (!hasOverdueBooks) {
            System.out.println("\nNo overdue books for this user.");
        }

        // Display total fine
        System.out.println("\nTOTAL FINE = " + totalFine);
    }

    // Show user notifications
    public void showUserNotifications(String userId) {
        List<K2557703_Notification> list = notificationService.getAllNotifications();

        boolean found = false;

        for (K2557703_Notification n : list) {
            if (n.getUserId().equals(userId)) {
                System.out.println(n.getMessage() + " (Date: " + n.getDate() + ")");
                n.markAsRead();
                found = true;
            }
        }

        if (!found) {
            System.out.println("You have no notifications.");
        }
    }

    // Remove book by its ID
    public void removeBook(String bookId) {
        K2557703_Book book = bookRepo.findById(bookId);

        if (book == null) {
            System.out.println("Book not found.");
            return;
        }

        bookRepo.removeBook(bookId);
        System.out.println("Book removed: " + book.getTitle());
    }

    // Remove user by their ID
    public void removeUser(String userId) {
        K2557703_User user = userRepo.findById(userId);

        if (user == null) {
            System.out.println("User not found.");
            return;
        }

        userRepo.removeUser(userId);
        System.out.println("User removed: " + user.getName());
    }

    // Show all books in the library
    public void viewAllBooks() {
        System.out.println("\n==== View All Books ====");
        System.out.println("------------------------");

        // Assuming getAllBooks() returns a list of all books in the system
        List<K2557703_Book> books = bookRepo.getAllBooks();

        // If no books are available
        if (books.isEmpty()) {
            System.out.println("No books available in the library.");
        } else {
            // Print the header row
            System.out.printf("%-10s %-50s %-30s %-20s\n", "Book ID", "Title", "Author", "Availability");
            System.out.println("-------------------------------------------------------------------------------------------------------------------");

            // Iterate through the list of books and display them
            for (K2557703_Book book : books) {
                // Print each book's details in a neat tabular format
                System.out.printf("%-10s %-50s %-30s %-20s\n", book.getBookId(), book.getTitle(), book.getAuthor(), book.getAvailabilityStatus());
            }

            System.out.println("-----------------------------------------------------------------------------------------------------------------------------------------------");
        }
    }

    // Show all users in the system
    public void showAllUsers() {
        System.out.println("\n==== View All Users ====");
        System.out.println("------------------------");

        // Get all users from the repository
        List<K2557703_User> users = userRepo.getAllUsers();

        // If no users are available
        if (users.isEmpty()) {
            System.out.println("No users available in the system.");
        } else {
            // Print the header row
            System.out.printf("%-15s %-30s %-30s %-20s %-20s\n", "User ID", "Name", "Email", "Phone", "Membership Type");
            System.out.println("-----------------------------------------------------------------------------------------------------------------------------------------------------");

            // Iterate through the list of users and display their details
            for (K2557703_User user : users) {
                // Print each user's details in a neat tabular format
                System.out.printf("%-15s %-30s %-30s %-20s %-20s\n", 
                    user.getUserId(), 
                    user.getName(), 
                    user.getEmail(), 
                    user.getContactNumber(), 
                    user.getMembershipType().getClass().getSimpleName());
            }

            System.out.println("-----------------------------------------------------------------------------------------------------------------------------------------------------");
        }
    }

   public void showReservationsForUser(String userId) {
    System.out.println("\n==== Reservations for user: " + userId + " ====");
    System.out.println("----------------------------------------------------");

    // Fetch all reservations
    List<K2557703_Reservation> allReservations = reservationRepo.getAllReservations();

    // Display total reservations
    System.out.printf("Total reservations: %-3d\n", allReservations.size());  // Neatly aligned total count
    System.out.println("----------------------------------------------------------------------------------------------------------------------------------------------------------");

    // Check if any reservations exist for the user
    boolean found = false;
    for (K2557703_Reservation r : allReservations) {
        // Only display reservations for the specific user
        if (r.getUser().getUserId().equals(userId)) {
            // Print reservation details in a formatted way
            System.out.printf("Reservation ID: %-10s | Book: %-40s | Reserved on: %-12s | Notified: %-5b\n", 
                r.getReservationId(), 
                r.getBook().getTitle(), 
                r.getReservationDate(), 
                r.isNotified());
            found = true;
        }
    }

    if (!found) {
        System.out.println("No reservations found for user: " + userId);
    }

    System.out.println("----------------------------------------------------------------------------------------------------------------------------------------------------------");
}


    
    
    public void showAllReservations() {
    System.out.println("\n==== View All Reservations ====");
    System.out.println("-------------------------------");

    // Get all reservations from the repository
    List<K2557703_Reservation> reservations = reservationRepo.getAllReservations();

    // If no reservations are available
    if (reservations.isEmpty()) {
        System.out.println("No reservations available in the system.");
    } else {
        // Print the header row
        System.out.printf("%-15s %-15s %-15s %-20s\n", "Reservation ID", "User ID", "Book ID", "Reservation Date");
        System.out.println("----------------------------------------------------------");

        // Iterate through the list of reservations and display their details
        for (K2557703_Reservation reservation : reservations) {
            // Print each reservation's details in a neat tabular format
            System.out.printf("%-15s %-15s %-15s %-20s\n", 
                reservation.getReservationId(), 
                reservation.getUser().getUserId(), 
                reservation.getBook().getBookId(), 
                reservation.getReservationDate());
        }

        System.out.println("----------------------------------------------------------");
    }
}



    // Show all borrow records
    public void showAllBorrowRecords() {
        System.out.println("\n==== View All Borrow Records ====");
        System.out.println("-------------------------------");

        // Get all borrow records from the repository
        List<K2557703_BorrowRecord> borrowRecords = recordRepo.getAllRecords();

        // If no borrow records are available
        if (borrowRecords.isEmpty()) {
            System.out.println("No borrow records available in the system.");
        } else {
            // Print the header row
            System.out.printf("%-20s %-15s %-15s %-20s %-20s\n", "Borrow Record ID", "User ID", "Book ID", "Borrow Date", "Due Date");
            System.out.println("--------------------------------------------------------------------");

            // Iterate through the list of borrow records and display their details
            for (K2557703_BorrowRecord record : borrowRecords) {
                // Print each borrow record's details in a neat tabular format
                System.out.printf("%-20s %-15s %-15s %-20s %-20s\n", 
                    record.getTransactionId(), 
                    record.getUser().getUserId(), // Assuming the User object has getUserId()
                    record.getBook().getBookId(), // Assuming the Book object has getBookId()
                    record.getBorrowDate(), // Assuming getBorrowDate() returns a formatted date string
                    record.getDueDate()); // Assuming getDueDate() returns a formatted date string
            }

            System.out.println("--------------------------------------------------------------------");
        }
    }

   



    // Show borrowed books history for a specific user
    public void showBorrowedBooksHistory(String userId) {
        System.out.println("\n=== Borrowed Books History for User: " + userId + " ===");

        List<K2557703_BorrowRecord> borrowedBooks = recordRepo.getAllRecords();

        // check if there are borrowed books
        boolean hasBooks = false;

        for (K2557703_BorrowRecord record : borrowedBooks) {
            if (record.getUser().getUserId().equals(userId) && record.getReturnDate() == null) {
                hasBooks = true;
                // Print details with clear formatting
                System.out.println("\n--------------------------------------------");
                System.out.println("Book Title: " + record.getBook().getTitle());
                System.out.println("Book ID: " + record.getBook().getBookId());
                System.out.println("Due Date: " + record.getDueDate());
                System.out.println("Borrowed By: " + record.getUser().getName());
                System.out.println("--------------------------------------------");
            }
        }

        if (!hasBooks) {
            System.out.println("No borrowed books found for this user.");
        }
    }

    // Get all categories of books in the system
    public Set<String> getAllCategories() {
        Set<String> categories = new HashSet<>();
        for (K2557703_Book b : bookRepo.getAllBooks()) {
            categories.add(b.getCategory());
        }
        return categories;
    }

    // Get books by category
    public List<K2557703_Book> getBooksByCategory(String category) {
        List<K2557703_Book> result = new ArrayList<>();
        for (K2557703_Book b : bookRepo.getAllBooks()) {
            if (b.getCategory().equalsIgnoreCase(category)) {
                result.add(b);
            }
        }
        return result;
    }
    
    
    public void updateBook(String bookId, Scanner sc) {
    // Get the new details from the librarian
    System.out.print("Enter title: ");
    String newTitle = sc.nextLine();

    System.out.print("Enter author: ");
    String newAuthor = sc.nextLine();

    System.out.print("Enter category: ");
    String newCategory = sc.nextLine();

    System.out.print("Enter ISBN: ");
    String newISBN = sc.nextLine();

    // Find the book by ID
    K2557703_Book book = bookRepo.findById(bookId);
    if (book == null) {
        System.out.println("Book not found.");
        return;
    }

    // Update the book details
    book.setTitle(newTitle);
    book.setAuthor(newAuthor);
    book.setCategory(newCategory);
    book.setISBN(newISBN);
    System.out.println("Book updated successfully.");
}

}
