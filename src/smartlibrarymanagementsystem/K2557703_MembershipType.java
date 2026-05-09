package smartlibrarymanagementsystem;

// ----------------------------------------------
// This abstract class is for the Strategy Pattern
// It represents different membership types 
// (Student, Faculty, Guest).
// Each membership has different fine rates,
// borrow limits, and due date durations.
// ----------------------------------------------

public abstract class K2557703_MembershipType {

    // This method returns the borrowing limit for the specific membership type
    public abstract int getBorrowLimit();

    // This method returns the fine amount PER DAY for late returns
    public abstract double getFineRate();

    // This method returns the number of days the user can borrow a book
    public abstract int getDueDays();

    // This method calculates the fine for late returns based on late days
    public double calculateFine(int lateDays) {
        return lateDays * getFineRate();  // Fine = Late Days * Fine Rate
    }
    
    // This method returns the type of membership (e.g., Student, Faculty, or Guest)
    public abstract String getTypeName();
}
