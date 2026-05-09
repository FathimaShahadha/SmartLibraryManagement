package smartlibrarymanagementsystem;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class K2557703_NotificationService {

    private List<K2557703_Notification> notificationList; // Store all notifications
    private Map<String, K2557703_User> subscribers; // User subscriptions

    public K2557703_NotificationService() {
        notificationList = new ArrayList<>();  // Initialize the list to store notifications
        subscribers = new HashMap<>();  // Initialize the map to store subscribers by userId
    }

    // Subscribe a user to notifications
    public void subscribe(K2557703_User user) {
        subscribers.put(user.getUserId(), user);  // Add the user to the subscription map
        System.out.println(user.getName() + " is now subscribed to notifications.");
    }

    // Unsubscribe a user from notifications
    public void unsubscribe(K2557703_User user) {
        subscribers.remove(user.getUserId());  // Remove the user from the subscription map
        System.out.println(user.getName() + " unsubscribed from notifications.");
    }

    // Notify a specific user about a message
    public void notifyUser(String userId, String message) {
        K2557703_User user = subscribers.get(userId);  // Get the user by userId

        if (user != null) {
            // Generate a unique notification ID
            String notificationId = java.util.UUID.randomUUID().toString();

            // Create the notification
            K2557703_Notification notification = new K2557703_Notification(notificationId, userId, message);

            // Add notification to the user's queue
            user.addNotification(notification.toString());

            System.out.println("NOTIFICATION SENT TO " + user.getName() + ": " + message);
        } else {
            System.out.println("User " + userId + " is not subscribed.");  // Error if user not found
        }
    }

    // Notify all subscribed users about a message
    public void notifyAllUsers(String message) {
        for (K2557703_User user : subscribers.values()) {  // Iterate over all subscribers
            String notificationId = java.util.UUID.randomUUID().toString();  // Generate unique ID

            // Create the notification
            K2557703_Notification notification = new K2557703_Notification(notificationId, user.getUserId(), message);

            notificationList.add(notification); // Add to the notification list

            // Notify the user (Observer Pattern)
            user.update(notification);  // User reacts to the notification

            System.out.println("NOTIFICATION TO " + user.getName() + ": " + message);
        }
    }

    // Get all notifications
    public List<K2557703_Notification> getAllNotifications() {
        return notificationList;  // Return the list of all notifications
    }

    // Get notifications for a specific user
    public List<K2557703_Notification> getUserNotifications(String userId) {
        List<K2557703_Notification> userNotifications = new ArrayList<>();  // List to store user notifications
        for (K2557703_Notification notification : notificationList) {
            if (notification.getUserId().equals(userId)) {  // Check if notification belongs to the user
                userNotifications.add(notification);  // Add to user's notification list
            }
        }
        return userNotifications;  // Return user's notifications
    }
}
