package On_tap.De_3;

public abstract class ElectricBill {

    private String billId;
    private String customerName;
    private double kwhUsed;

    public ElectricBill(String billId, String customerName, double kwhUsed) {
        this.billId = billId;
        this.customerName = customerName;
        this.kwhUsed = kwhUsed;
    }

    public String getBillId() {
        return billId;
    }

    public void setBillId(String billId) {
        this.billId = billId;
    }

    public String getCustomerName() {
        return customerName;
    }

    public void setCustomerName(String customerName) {
        this.customerName = customerName;
    }

    public double getKwhUsed() {
        return kwhUsed;
    }

    public void setKwhUsed(double kwhUsed) {
        this.kwhUsed = kwhUsed;
    }

    public abstract double calculateTotal();
}
