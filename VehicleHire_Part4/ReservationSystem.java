import java.util.*;
import java.io.*;
import java.awt.FileDialog;

public class ReservationSystem {
    private Map<String, Vehicle> vehicleMap = new HashMap<>();
    private Map<String, Customer> customerMap = new HashMap<>();
    private Map<String, VehicleReservation> reservationMap = new HashMap<>();
    private Random randomGenerator = new Random();
    private String currentVehicleType = "";
    private Diary reservationDiary = new Diary();
    private int lastReservationNo = 0;
    
        /**
     * Generates sequential reservation numbers
     */
    private String generateReservationNo() {
        lastReservationNo++;
        return String.format("%06d", lastReservationNo);
    }
    
        /**
     * Stores a validated reservation
     */
    public void storeReservation(VehicleReservation reservation) {
        reservationMap.put(reservation.getReservationNo(), reservation);
        reservationDiary.addReservation(reservation);
    }

    /**
     * Creates a new vehicle reservation
     */
    public boolean createReservation(String customerID, String vehID, 
                                    String startDateStr, int days) {
        try {
            // Validate inputs
            if (!customerMap.containsKey(customerID)) {
                System.out.println("Invalid customer ID");
                return false;
            }
            if (!vehicleMap.containsKey(vehID)) {
                System.out.println("Invalid vehicle ID");
                return false;
            }
            
            Date startDate = DateUtil.convertStringToDate(startDateStr);
            
            // Check availability
            if (isVehicleBooked(vehID, startDate, days)) {
                System.out.println("Vehicle unavailable for selected dates");
                return false;
            }

            // Create and store reservation
            String reservationNo = generateReservationNo();
            VehicleReservation reservation = new VehicleReservation(
                reservationNo, vehID, customerID, startDate, days);
            
            storeReservation(reservation);
            return true;
            
        } catch (Exception e) {
            System.err.println("Reservation failed: " + e.getMessage());
            return false;
        }
    }

    /**
     * Checks vehicle availability
     */
    private boolean isVehicleBooked(String vehID, Date startDate, int days) {
        Date currentDate = startDate;
        for (int i = 0; i < days; i++) {
            VehicleReservation[] dailyReservations = 
                reservationDiary.getReservations(currentDate);
            
            if (dailyReservations != null) {
                for (VehicleReservation res : dailyReservations) {
                    if (res.getVehID().equals(vehID)) {
                        return true;
                    }
                }
            }
            currentDate = DateUtil.nextDate(currentDate);
        }
        return false;
    }

    /**
     * Displays reservations within date range
     */
    public void displayReservations(String startStr, String endStr) {
        try {
            Date start = DateUtil.convertStringToDate(startStr);
            Date end = DateUtil.convertStringToDate(endStr);
            reservationDiary.printEntries(start, end);
        } catch (Exception e) {
            System.err.println("Invalid date format: " + e.getMessage());
        }
    }

    // new 

    //Loads vehicle data from selected file
     
    public void readVehicleData() {
        FileDialog dialog = new FileDialog((java.awt.Frame) null, 
            "Select Vehicle Data File", FileDialog.LOAD);
        dialog.setVisible(true);
        
        try (Scanner scanner = new Scanner(new File(dialog.getDirectory() + dialog.getFile()))) {
            scanner.useDelimiter("\\s*,\\s*|\\n");
            
            while (scanner.hasNextLine()) {
                String line = scanner.nextLine().trim();
                
                if (line.startsWith("[")) {
                    currentVehicleType = line.replaceAll("[\\[\\]]", "").trim();
                } else if (!line.isEmpty() && !line.startsWith("//")) {
                    processVehicleLine(line);
                }
            }
        } catch (FileNotFoundException e) {
            System.err.println("Vehicle data file not found: " + e.getMessage());
        }
    }

private void processVehicleLine(String line) {
    try (Scanner lineScanner = new Scanner(line)) {
        lineScanner.useDelimiter("\\s*,\\s*");
        
        // 1. Validate vehicle type before creation
        if (currentVehicleType.isEmpty()) {
            System.err.println("Skipping line - No vehicle type specified: " + line);
            return;
        }
        
        // 2. Create appropriate vehicle instance
        Vehicle vehicle = createVehicle();
        if (vehicle == null) {
            System.err.println("Skipping line - Unknown vehicle type: " + currentVehicleType);
            return;
        }

        // 3. Read data with validation
        try {
            vehicle.readData(lineScanner);
        } catch (Exception e) {
            System.err.println("Error reading vehicle data: " + e.getMessage());
            System.err.println("Problematic line: " + line);
            return;
        }

        // 4. Validate vehicle ID format
        if (vehicle.getVehID() == null || vehicle.getVehID().isEmpty()) {
            System.err.println("Skipping vehicle with empty ID: " + line);
            return;
        }

        // 5. Check for duplicate IDs
        if (vehicleMap.containsKey(vehicle.getVehID())) {
            System.err.println("Duplicate vehicle ID detected: " + vehicle.getVehID());
            System.err.println("Conflicting line: " + line);
            return;
        }

        // 6. Store valid vehicle
        vehicleMap.put(vehicle.getVehID(), vehicle);
        
    } catch (Exception e) {
        System.err.println("Critical error processing line: " + line);
        e.printStackTrace();
    }
}

    private Vehicle createVehicle() {
        switch (currentVehicleType.toLowerCase()) {
            case "car data": return new Car();
            case "van data": return new Van();
            case "truck data": return new Truck();
            default: return null;
        }
    }

    /**
     * Loads customer data from selected file
     */
    public void readCustomerData() {
        FileDialog dialog = new FileDialog((java.awt.Frame) null, 
            "Select Customer Data File", FileDialog.LOAD);
        dialog.setVisible(true);
        
        try (Scanner scanner = new Scanner(new File(dialog.getDirectory() + dialog.getFile()))) {
            while (scanner.hasNextLine()) {
                String line = scanner.nextLine().trim();
                if (!line.isEmpty() && !line.startsWith("//")) {
                    processCustomerLine(line);
                }
            }
        } catch (FileNotFoundException e) {
            System.err.println("Customer data file not found: " + e.getMessage());
        }
    }

    private void processCustomerLine(String line) {
        try (Scanner lineScanner = new Scanner(line)) {
            lineScanner.useDelimiter("\\s*,\\s*");
            Customer customer = new Customer();
            customer.readData(lineScanner);
            storeCustomer(customer);
        }
    }

    /**
     * Stores customer with unique ID generation
     */
    public void storeCustomer(Customer customer) {
        if (customer.getCustomerID().equals("unknown")) {
            String newID;
            do {
                newID = generateCustomerID("CUST-", 6);
            } while (customerMap.containsKey(newID));
            customer.setCustomerID(newID);
        }
        customerMap.put(customer.getCustomerID(), customer);
    }

    private String generateCustomerID(String prefix, int length) {
        return prefix + String.format("%0" + length + "d", 
            randomGenerator.nextInt((int) Math.pow(10, length)));
    }

    /**
     * Saves customer data to file
     */
    public void writeCustomerData() {
        FileDialog dialog = new FileDialog((java.awt.Frame) null, 
            "Save Customer Data", FileDialog.SAVE);
        dialog.setVisible(true);
        
        if (dialog.getFile() != null) {
            try (PrintWriter writer = new PrintWriter(
                dialog.getDirectory() + dialog.getFile())) {
                for (Customer customer : customerMap.values()) {
                    customer.writeData(writer);
                }
            } catch (FileNotFoundException e) {
                System.err.println("Error saving customer data: " + e.getMessage());
            }
        }
    }

    // Display methods
    public void printAllVehicles() {
        System.out.println("\n=== Vehicle List ===");
        for (Vehicle v : vehicleMap.values()) {
            v.printDetails();
            System.out.println("---------------------");
        }
    }

    public void printAllCustomers() {
        System.out.println("\n=== Customer List ===");
        for (Customer c : customerMap.values()) {
            c.printDetails();
            System.out.println("---------------------");
        }
    }

    // Retrieval methods
    public Vehicle getVehicle(String vehID) {
        return vehicleMap.get(vehID);
    }

    public Customer getCustomer(String customerID) {
        return customerMap.get(customerID);
    }
}