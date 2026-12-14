package On_tap.De_1.Cau_2;

import java.util.Arrays;

public class TestTelecom {
    public static void main(String[] args) {
        Contract[] contracts = new Contract[3];

        contracts[0] = new StandardPlan("S01", "Minh", 100);
        contracts[1] = new BusinessPlan("B01", "Cac", 50, "T01");
        contracts[2] = new StandardPlan("S02", "Lon", 70);

        Arrays.sort(contracts, (a, b) -> Double.compare(b.calculateFee(), a.calculateFee()));

        for (Contract contract : contracts) {
            System.out.println(contract.getCustomerName() + " - " + contract.calculateFee());
        }
    }
}
