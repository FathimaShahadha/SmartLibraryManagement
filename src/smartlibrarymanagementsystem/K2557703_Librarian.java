package smartlibrarymanagementsystem;

// --------------------------------------------------------
// This class represents a Librarian in the library system.
// It EXTENDS the User class (Inheritance).
// Librarians have extra details like employeeId and role.
// --------------------------------------------------------

public class K2557703_Librarian extends K2557703_User {

    // Extra attributes specific to the librarian
    private String employeeId;  // Unique ID for the librarian
    private String role;        // Role of the librarian (e.g., Head Librarian, Assistant Librarian)

    // --------------------------
    // Constructor
    // --------------------------
    public K2557703_Librarian(
            String userId,
            String name,
            String email,
            String contactNumber,
            String address,
            String password,
            K2557703_MembershipType membershipType,
            String employeeId,
            String role
    ) {
        // Calling the parent (User) constructor to initialize basic user details
        super(userId, name, email, contactNumber, address, password, membershipType);

        // Initializing the extra attributes for the librarian
        this.employeeId = employeeId;
        this.role = role;
    }

    // --------------------------
    // Getters and Setters
    // (Encapsulation: private properties + public access)
    // --------------------------

    public String getEmployeeId() {
        return employeeId;  // Return the employee ID of the librarian
    }

    public void setEmployeeId(String employeeId) {
        this.employeeId = employeeId;  // Set the employee ID of the librarian
    }

    public String getRole() {
        return role;  // Return the role of the librarian
    }

    public void setRole(String role) {
        this.role = role;  // Set the role of the librarian
    }

    // --------------------------
    // Polymorphism: Overriding the printInfo() method from User
    // --------------------------
    @Override
    public void printInfo() {
        // Print the librarian's details
        System.out.println("Librarian Name: " + getName());
        System.out.println("Employee ID: " + employeeId);
        System.out.println("Role: " + role);
        System.out.println("Email: " + getEmail());
    }
}
