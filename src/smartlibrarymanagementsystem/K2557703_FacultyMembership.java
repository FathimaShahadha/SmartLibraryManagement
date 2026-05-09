package smartlibrarymanagementsystem;

public class K2557703_FacultyMembership extends K2557703_MembershipType {

    // Method to define the borrowing limit for Faculty membership
    @Override
    public int getBorrowLimit() {
        return 5; // Faculty can borrow 5 books
    }

    // Method to define the fine rate for Faculty membership
    @Override
    public double getFineRate() {
        return 20; // Fine of 20 for overdue books per day
    }

    // Method to define the due days for Faculty membership
    @Override
    public int getDueDays() {
        return 30; // Faculty have 30 days to return borrowed books
    }

    // Method to return the type of membership as a string
    @Override
    public String getTypeName() {
        return "Faculty"; // The membership type is "Faculty"
    }

}
