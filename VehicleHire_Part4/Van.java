// Van.java
import java.util.Scanner;

public class Van extends Commercial {
    private double loadVolume;
    private boolean slidingSideDoor;

    @Override
    public void readData(Scanner input) {
        super.readData(input);
        this.loadVolume = input.nextDouble();
        this.slidingSideDoor = input.next().trim().equalsIgnoreCase("Yes");
    }

    @Override
    public void printDetails() {
        super.printDetails();
        System.out.printf("Payload: %.0fkg | Volume: %.1fm³ | Sliding door: %s%n",
                payload, loadVolume, slidingSideDoor ? "Yes" : "No");
    }
}