package De_2_v2.Cau_2;

public class BankFactory {
    public static IBank getBank(String bankType) {
        if (bankType == null) {
            return null;
        }

        if (bankType.equalsIgnoreCase("TPBANK")) {
            return new TPBank();
        }

        if (bankType.equalsIgnoreCase("VIETCOMBANK")) {
            return new Vietcombank();
        }

        return null;
    }
}
