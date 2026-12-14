package On_tap.De_3;

public class HouseholdBill extends ElectricBill {

    public HouseholdBill(String billId, String customerName, double kwhUsed) {
        super(billId, customerName, kwhUsed);
    }

    @Override
    public double calculateTotal() {
        double fee = getKwhUsed() * 2500;

        if (getKwhUsed() > 100) {
            fee += 50000;
        }

        return fee;
    }
}
