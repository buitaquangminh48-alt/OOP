package On_tap.De_2.Cau2;

public class RoadTransport extends Transport {

    public RoadTransport(String trackingId, String receiverName, double weight) {
        super(trackingId, receiverName, weight);
    }

    @Override
    public double calculateCost() {
        double fee = getWeight() * 15000;

        if (getWeight() > 100) {
            fee -= 50000;
        }

        return fee;
    }
}
