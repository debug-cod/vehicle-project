public class Test {
    public static void main(String[] args) {
        ReservationSystem system = new ReservationSystem();
        
        // Load and display vehicle data
        System.out.println("Loading vehicle data...");
        system.readVehicleData();
        system.printAllVehicles();
        
        // Load and process customer data
        System.out.println("\nLoading customer data...");
        system.readCustomerData();
        system.printAllCustomers();
        
        // Save customer data
        System.out.println("\nSaving customer data...");
        system.writeCustomerData();
        
        // Demonstrate lookups
        System.out.println("\nSample lookups:");
        Vehicle v = system.getVehicle("TF-63403");
        if(v != null) v.printDetails();
        
        Customer c = system.getCustomer("CUST-000001");
        if(c != null) c.printDetails();
    }
}