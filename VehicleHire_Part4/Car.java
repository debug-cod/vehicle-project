import java.util.Scanner;

public class Car extends Vehicle {
    private String bodyType;
    private int noOfDoors;
    private int noOfSeats;

    @Override
    public void readData(Scanner input) {
        super.readData(input);
        this.bodyType = cleanField(input.next());
        this.noOfDoors = input.nextInt();
        this.noOfSeats = input.nextInt();
    }

    @Override
    public void printDetails() {
        super.printDetails();
        System.out.printf("Body Type: %s | Doors: %d | Seats: %d%n",
                bodyType, noOfDoors, noOfSeats);
    }
}
