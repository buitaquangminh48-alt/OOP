package On_tap.De_1.Cau_2;

public class BusinessPlan extends Contract {

    private String taxId;

    public BusinessPlan(String contractId, String customerName, double dataUsed, String taxId) {
        super(contractId, customerName, dataUsed);
        this.taxId = taxId;
    }

    public String getTaxId() {
        return taxId;
    }

    public void setTaxId(String taxId) {
        this.taxId = taxId;
    }

    @Override
    public double calculateFee() {
        return 500000.0;
    }
}
