package smartlibrarymanagementsystem;

// This class represents the Guest membership type
// A Guest user can borrow only 1 book, has a high fine rate, and a short borrowing period.
public class K2557703_GuestMembership extends K2557703_MembershipType {

    // Returns the borrow limit for Guest membership, which is 1 book
    @Override
    public int getBorrowLimit() {
        return 1; // Guest can borrow 1 book at a time
    }

    // Returns the fine rate for late returns for Guest membership, which is 100
    @Override
    public double getFineRate() {
        return 100; // Fine per day for late returns
    }

    // Returns the number of days a Guest can borrow a book
    @Override
    public int getDueDays() {
        return 7; // Due date is 7 days for Guest membership
    }

    // Returns the name of the membership type, which is "Guest"
    @Override
    public String getTypeName() {
        return "Guest"; // Guest membership type
    }
}
