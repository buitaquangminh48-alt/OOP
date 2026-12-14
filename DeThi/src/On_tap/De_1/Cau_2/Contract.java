package On_tap.De_1.Cau_2;

public abstract class Contract {

    private String contractId;
    private String customerName;
    private double dataUsed;

    public Contract(String contractId, String customerName, double dataUsed) {
        this.contractId = contractId;
        this.customerName = customerName;
        this.dataUsed = dataUsed;
    }

    public String getContractId() {
        return contractId;
    }

    public void setContractId(String contractId) {
        this.contractId = contractId;
    }

    public String getCustomerName() {
        return customerName;
    }

    public void setCustomerName(String customerName) {
        this.customerName = customerName;
    }

    public double getDateUsed() {
        return dataUsed;
    }

    public void setDateUsed(double dataUsed) {
        this.dataUsed = dataUsed;
    }

    public abstract double calculateFee();
}
