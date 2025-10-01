import java.util.Scanner;

public class Commercial extends Vehicle {
    protected double payload;

    @Override
    public void readData(Scanner input) {
        super.readData(input);
        this.payload = input.nextDouble();
    }
}
