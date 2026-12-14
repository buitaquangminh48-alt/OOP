package On_tap.De_3;

public class BusinessBill extends ElectricBill {

    private String taxId;

    public BusinessBill(String billId, String customerName, double kwhUsed, String taxId) {
        super(billId, customerName, kwhUsed);
        this.taxId = taxId;
    }

    public String getTaxId() {
        return taxId;
    }

    public void setTaxId(String taxId) {
        this.taxId = taxId;
    }

    @Override
    public double calculateTotal() {
        double fee = getKwhUsed() * 3000;
        return fee;
    }
}
