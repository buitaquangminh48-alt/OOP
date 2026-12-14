package On_tap.De_2.Cau2;

import java.text.DecimalFormat;
import java.util.Arrays;

public class TestTransport {
    public static void main(String[] args) {
        Transport[] transports = new Transport[3];

        transports[0] = new RoadTransport("R01", "dick", 150);
        transports[1] = new AirTransport("A01", "lol", 1000, "F01");
        transports[2] = new RoadTransport("R02", "nigga", 75);

        Arrays.sort(transports, (a, b) -> Double.compare(a.calculateCost(), b.calculateCost()));

        for (Transport transport : transports) {
            System.out.printf(
                    "Receiver name: %s - %.0f%n",
                    transport.getReceiverName(),
                    transport.calculateCost());
        }

        DecimalFormat df = new DecimalFormat("#,##0");

        for (Transport transport : transports) {
            System.out.println(
                    "Receiver name: " + transport.getReceiverName()
                            + " - " + df.format(transport.calculateCost()));
        }
    }
}
