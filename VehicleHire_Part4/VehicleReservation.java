import java.util.Date;
import java.util.Scanner;
import java.io.PrintWriter;

/**
 * Represents a vehicle reservation with unique ID and booking details
 */
public class VehicleReservation {
    private String reservationNo;
    private String vehID;
    private String customerID;
    private Date startDate;
    private int noOfDays;

    public VehicleReservation(String reservationNo, String vehID, 
                             String customerID, Date startDate, int noOfDays) {
        this.reservationNo = reservationNo;
        this.vehID = vehID;
        this.customerID = customerID;
        this.startDate = startDate;
        this.noOfDays = noOfDays;
    }

    /**
     * Reads reservation data from scanner input
     */
    public void readData(Scanner input) {
        reservationNo = input.next();
        vehID = input.next();
        customerID = input.next();
        startDate = DateUtil.convertStringToDate(input.next());
        noOfDays = input.nextInt();
    }

    /**
     * Writes reservation data to output stream
     */
    public void writeData(PrintWriter output) {
        output.println(String.join(",",
            reservationNo,
            vehID,
            customerID,
            DateUtil.convertDateToShortString(startDate),
            String.valueOf(noOfDays)
        ));
    }

    /**
     * Displays formatted reservation details
     */
    public void printDetails() {
        System.out.println("Reservation #" + reservationNo);
        System.out.println("Vehicle: " + vehID + " | Customer: " + customerID);
        System.out.println("Start Date: " + DateUtil.convertDateToLongString(startDate));
        System.out.println("Duration: " + noOfDays + " days");
    }

    @Override
    public String toString() {
        return String.format("[%s] %s ➔ %s (%d days)",
            reservationNo, vehID, customerID, noOfDays);
    }

    // Getters
    public String getReservationNo() { return reservationNo; }
    public String getVehID() { return vehID; }
    public String getCustomerID() { return customerID; }
    public Date getStartDate() { return startDate; }
    public int getNoOfDays() { return noOfDays; }
}