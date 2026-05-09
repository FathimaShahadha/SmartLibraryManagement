package smartlibrarymanagementsystem;

public class K2557703_StudentMembership extends K2557703_MembershipType {

    // Method to return the borrowing limit for students
    @Override
    public int getBorrowLimit() {
        return 3;  // Students can borrow a maximum of 3 books
    }

    // Method to return the fine rate for students (per day)
    @Override
    public double getFineRate() {
        return 50;  // Fine rate is LKR 50 per day for overdue books
    }

    // Method to return the number of days students can borrow a book
    @Override
    public int getDueDays() {
        return 14;  // Books are due 14 days after borrowing
    }

    // Method to return the type name for this membership
    @Override
    public String getTypeName() {
        return "Student";  // This membership type is for students
    }
}
