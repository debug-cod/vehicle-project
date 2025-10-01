import java.util.Scanner;
import java.util.List;
import java.util.ArrayList;

public class Vehicle {
    protected String group;
    protected String vehID;
    protected String regNo;
    protected String make;
    protected String model;
    protected boolean airCon;
    protected double engineSize;
    protected String fuelType;
    protected String gearbox;
    protected String transmission;
    protected int mileage;
    protected String dateFirstRegistered;
    
        public String getVehID() {
        return vehID;
    }


    public Vehicle() {}

    public void readData(Scanner input) {
        this.group = cleanField(input.next());
        this.vehID = cleanField(input.next());
        this.regNo = cleanField(input.next());
        this.make = cleanField(input.next());
        this.model = cleanField(input.next());
        this.airCon = input.next().trim().equalsIgnoreCase("Yes");
        this.engineSize = input.nextDouble();
        this.fuelType = cleanField(input.next());
        this.gearbox = cleanField(input.next());
        this.transmission = cleanField(input.next());
        this.mileage = input.nextInt();
        this.dateFirstRegistered = cleanField(input.next());
    }

    protected String cleanField(String raw) {
        return raw.trim().replaceAll("^\\s+", "").replaceAll("\\s+$", "");
    }

    public void printDetails() {
        System.out.printf("%s %s Group: %s Vehicle Id: %s%n",
                make, model, group, vehID);
        System.out.printf("Air conditioning/Climate Control: %s%n",
                airCon ? "Yes" : "No");
        System.out.printf("Engine Size: %.1f Fuel: %s%n",
                engineSize, fuelType);
        System.out.printf("Gearbox: %s Transmission: %s%n",
                gearbox, transmission);
        System.out.printf("Mileage: %d Date first registered: %s%n",
                mileage, dateFirstRegistered);
    }
}