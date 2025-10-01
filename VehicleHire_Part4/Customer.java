import java.util.Scanner;
import java.io.PrintWriter;

public class Customer {
    private String customerID;
    private String surname;
    private String firstName;
    private String otherInitials;
    private String title;

    public Customer() {
        this.customerID = "unknown";
    }

    public Customer(String surname, String firstName, String otherInitials, String title) {
        this();
        this.surname = surname;
        this.firstName = firstName;
        this.otherInitials = otherInitials;
        this.title = title;
    }

    /**
     * Reads customer data from scanner input
     * @param input Scanner with comma-separated data
     */
    public void readData(Scanner input) {
        customerID = clean(input.next());
        surname = clean(input.next());
        firstName = clean(input.next());
        otherInitials = clean(input.next());
        title = clean(input.next());
    }

    /**
     * Writes customer data to output stream
     * @param output Target PrintWriter for data export
     */
    public void writeData(PrintWriter output) {
        output.println(String.join(",", 
            customerID,
            surname,
            firstName,
            otherInitials.isEmpty() ? "" : otherInitials,
            title
        ));
    }

    /**
     * Displays formatted customer information
     */
    public void printDetails() {
        System.out.printf("%s %s %s (%s) ID: %s%n",
            title, firstName, surname,
            otherInitials.isEmpty() ? "No initials" : otherInitials,
            customerID
        );
    }

    private String clean(String data) {
        return data.trim();
    }

    // Getters & Setters
    public String getCustomerID() { return customerID; }
    public void setCustomerID(String id) { customerID = id; }
}
