package On_tap.De_2.Cau2;

public class AirTransport extends Transport {

    private String flightNumber;

    public AirTransport(String trackingId, String receiverName, double weight, String flightNumber) {
        super(trackingId, receiverName, weight);
        this.flightNumber = flightNumber;
    }

    public String getFlightNumber() {
        return flightNumber;
    }

    public void setFlightNumber(String flightNumber) {
        this.flightNumber = flightNumber;
    }

    @Override
    public double calculateCost() {
        double fee = getWeight() * 50000 + 100000;
        return fee;
    }
}
