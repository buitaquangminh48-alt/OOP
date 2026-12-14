package On_tap.De_1.Cau_2;

public class StandardPlan extends Contract {

    public StandardPlan(String contractId, String customerName, double dataUsed) {
        super(contractId, customerName, dataUsed);
    }

    @Override
    public double calculateFee() {
        double fee = getDateUsed() * 5000;

        if (getDateUsed() > 50) {
            fee += 50000;
        }

        return fee;
    }
}
