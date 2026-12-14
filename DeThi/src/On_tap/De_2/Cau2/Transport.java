package On_tap.De_2.Cau2;

public abstract class Transport {

    private String trackingId;
    private String receiverName;
    private double weight;

    public Transport(String trackingId, String receiverName, double weight) {
        this.trackingId = trackingId;
        this.receiverName = receiverName;
        this.weight = weight;
    }

    public String getTrackingId() {
        return trackingId;
    }

    public void setTrackingId(String trackingId) {
        this.trackingId = trackingId;
    }

    public String getReceiverName() {
        return receiverName;
    }

    public void setReceiverName(String receiverName) {
        this.receiverName = receiverName;
    }

    public double getWeight() {
        return weight;
    }

    public void setWeight(double weight) {
        this.weight = weight;
    }

    public abstract double calculateCost();
}
