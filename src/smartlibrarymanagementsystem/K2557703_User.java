package smartlibrarymanagementsystem;

import java.util.ArrayList;
import java.util.LinkedList;
import java.util.List;
import java.util.Queue;

// User class for the Smart Library System
// Uses MembershipType object

public class K2557703_User {

// basic details
private String userId;
private String name;
private String email;
private String contactNumber;
private String address;
private String password;


// membership object (Student, Faculty, Guest)
private K2557703_MembershipType membershipType;
// return the membership object
public K2557703_MembershipType getMembershipType() {
    return membershipType;
}

// list to store all borrowed book IDs
private List<String> borrowedHistory;

// queue for notifications
private Queue<String> notificationQueue;

// how many books the user is holding now
private int currentBorrowedCount;

// list to store active borrowed books
private List<K2557703_BorrowRecord> borrowedBooks = new ArrayList<>();

// getter for active borrowed books
public List<K2557703_BorrowRecord> getBorrowedBooks() {
    return borrowedBooks;
}


// constructor with membership object
public K2557703_User(
        String userId,
        String name,
        String email,
        String contactNumber,
        String address,
        String password,
        K2557703_MembershipType membershipType) {

    // save basic details
    this.userId = userId;
    this.name = name;
    this.email = email;
    this.contactNumber = contactNumber;
    this.address = address;
    this.password = password;


    // save membership object
    this.membershipType = membershipType;

    // create empty list and queue
    this.borrowedHistory = new ArrayList<>();
    this.notificationQueue = new LinkedList<>();

    // start with zero borrowed books
    this.currentBorrowedCount = 0;
    
}



    // Observer Pattern: Method to receive notifications
    public void update(K2557703_Notification notification) {
        // Handle the notification (e.g., display it to the user)
        System.out.println("New notification for " + name + ": " + notification.getMessage());

        // Mark the notification as read once it is displayed
        notification.markAsRead();
    }

    
// getters and setters
public String getUserId() {
    return userId;
}

public String getName() {
    return name;
}

public String getEmail() {
    return email;
}
public String getPassword(){
    return password;
}


public void setEmail(String email) {
    this.email = email;
}

public String getContactNumber() {
    return contactNumber;
}

public void setContactNumber(String contactNumber) {
    this.contactNumber = contactNumber;
}

public String getAddress() {
    return address;
}

public void setAddress(String address) {
    this.address = address;
}



// borrow history
public void addBorrowHistory(String bookId) {
    borrowedHistory.add(bookId);
    currentBorrowedCount++;
}

public void reduceBorrowCount() {
    if (currentBorrowedCount > 0) {
        currentBorrowedCount--;
    }
}

public int getCurrentBorrowedCount() {
    return currentBorrowedCount;
}

public List<String> getBorrowedHistory() {
    return borrowedHistory;
}

// notification queue
public void addNotification(String message) {
    notificationQueue.add(message);
}

public String getNextNotification() {
    return notificationQueue.poll();
}

// simple method to print basic user info
public void printInfo() {
    System.out.println("User Name: " + name);
    System.out.println("Email: " + email);
}



    // This method will now be inside the K2557703_User class

    // This method displays notifications for the user
   public void viewNotifications() {
    if (notificationQueue.isEmpty()) {
        System.out.println("You have no new notifications.");
    } else {
        System.out.println("\n=== Notifications for " + name + " ===");
        while (!notificationQueue.isEmpty()) {
            String notification = getNextNotification();  // Fetch and display the next notification
            System.out.println(notification);
        }
    }
}

    



@Override
public String toString() {
    // use membership type's name method
    return userId + " - " + name + " (" + membershipType.getTypeName() + ")";
}




}