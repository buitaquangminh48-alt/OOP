package On_tap.De_3;

import java.text.DecimalFormat;
import java.util.Arrays;

public class TestBill {
    public static void main(String[] args) {
        ElectricBill[] electricBills = new ElectricBill[3];

        electricBills[0] = new HouseholdBill("H01", "Buoi", 4000);
        electricBills[1] = new BusinessBill("B01", "Chem chep", 100000, "T01");
        electricBills[2] = new HouseholdBill("H02", "Dai", 3000);

        Arrays.sort(electricBills, (a, b) -> Double.compare(a.calculateTotal(), b.calculateTotal()));

        for (ElectricBill electricBill : electricBills) {
            System.out.printf(
                    "Customer name: %s - %.0f%n",
                    electricBill.getCustomerName(),
                    electricBill.calculateTotal());
        }

        DecimalFormat df = new DecimalFormat("#,##0");

        for (ElectricBill electricBill : electricBills) {
            System.out.println("Customer name: " + electricBill.getCustomerName() + " - "
                    + df.format(electricBill.calculateTotal()));
        }
    }
}
