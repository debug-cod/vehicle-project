import java.util.Scanner;
import java.util.ArrayList;
import java.util.List;

public class Truck extends Commercial {
    private List<String> attributes = new ArrayList<>();

    @Override
    public void readData(Scanner input) {
        super.readData(input);
        while (input.hasNext()) {
            attributes.add(cleanField(input.next()));
        }
    }

    @Override
    public void printDetails() {
        super.printDetails();
        System.out.println("Attributes: " + String.join(", ", attributes));
    }
}
