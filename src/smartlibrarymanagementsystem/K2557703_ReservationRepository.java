package smartlibrarymanagementsystem;

import java.time.LocalDate;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class K2557703_ReservationRepository {

    // Using Map for efficient access by reservation ID
    private Map<String, K2557703_Reservation> records = new HashMap<>();

    // Add a new reservation to the repository
    public void addReservation(K2557703_Reservation reservation) {
        records.put(reservation.getReservationId(), reservation); // Store using reservation ID
    }

    // Retrieve all reservations
    public List<K2557703_Reservation> getAllReservations() {
        return new ArrayList<>(records.values());  // Return all reservations as a List
    }

    // Get all reservations for a specific user
    public List<K2557703_Reservation> getByUserId(String userId) {
        List<K2557703_Reservation> result = new ArrayList<>();  // List to hold matching reservations

        // Iterate over all reservations and check if the user ID matches
        for (K2557703_Reservation reservation : records.values()) {
            if (reservation.getUser().getUserId().equals(userId)) {
                result.add(reservation);  // Add to result if user ID matches
            }
        }

        return result;  // Return the list of matching reservations
    }

    // Create a reservation and add it to the repository
    public K2557703_Reservation createReservation(K2557703_User user, K2557703_Book book) {
        String reservationId = "R" + (records.size() + 1);  // Generating unique reservation ID
        K2557703_Reservation reservation = new K2557703_Reservation(reservationId, user, book, LocalDate.now());
        records.put(reservationId, reservation); // Add to repository
        return reservation;
    }

    // Cancel a reservation by reservation ID
    public void cancelReservation(String reservationId) {
        // Find and remove the reservation with the given ID
        K2557703_Reservation removed = records.remove(reservationId);  // Remove by reservation ID

        if (removed != null) {
            System.out.println("Reservation with ID " + reservationId + " has been cancelled.");
        } else {
            System.out.println("Reservation with ID " + reservationId + " not found.");
        }
    }
}
