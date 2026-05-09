package smartlibrarymanagementsystem;

import java.time.LocalDate;

// -----------------------------------------------------------
// This class represents ONE notification message.
// A notification is sent to a user for things like:
//  - Overdue books
//  - Due date reminders
//  - Reserved book becoming available
// -----------------------------------------------------------

public class K2557703_Notification {

   

    private String notificationId;  // Unique ID for each notification
    private String userId;          // The user who should receive the message
    private String message;         // The actual notification text
    private LocalDate date;         // The date the message was created
    private boolean read;           // Indicates if the user has seen the notification (true/false)

    public K2557703_Notification(String notificationId, String userId, String message) {

        // Simple assignments (beginner-level)
        this.notificationId = notificationId;
        this.userId = userId;
        this.message = message;
        this.date = LocalDate.now();  // Auto set today's date
        this.read = false;            // Initially, the notification is unread
    }

    // ------------------------------
    // Getters and Setters (Encapsulation)
    // ------------------------------

    public String getNotificationId() {
        return notificationId;  // Return the notification ID
    }

    public String getUserId() {
        return userId;  // Return the user ID associated with this notification
    }

    public String getMessage() {
        return message;  // Return the message content of the notification
    }

    public LocalDate getDate() {
        return date;  // Return the date when the notification was created
    }

    public boolean isRead() {
        return read;  // Return true if the notification has been marked as read
    }

    // Mark the notification as read
    public void markAsRead() {
        this.read = true;  // Change the status to "read"
    }

    // ------------------------------
    // Simple display text
    // ------------------------------
    @Override
    public String toString() {
        return "Notification: " + message + " (Date: " + date + ")";  // Return a simple string representation of the notification
    }
}
