package De_2_v2.Cau_2;

import java.text.DecimalFormat;

public class Vietcombank implements IBank {

    @Override
    public void tkTienLai(double soTienVay, int soThang) {
        DecimalFormat df = new DecimalFormat();
        double tienGoc = soTienVay / soThang;
        double tienLai = soTienVay;

        double tongTienLai = 0;
        System.out.printf("%-10s %-15s %-15s%n", "Thang", "TienGoc", "TienLai");
        for (int i = 0; i < soThang; i++) {
            System.out.printf("%-10s %-15s %-15s%n", (i + 1), df.format(tienGoc), df.format(tienLai * laiXuatThang));
            tongTienLai += tienLai * laiXuatThang;
            tienLai -= tienGoc;
        }
        System.out.println("Tong tien lai: " + df.format(tongTienLai));
    }

    public Vietcombank() {
    }

    private final String nameBank = "VietcomBank";
    private final double laiXuatThang = 0.08;

    @Override
    public String getNameBank() {
        return nameBank;
    }

    @Override
    public double getLaiXuatThang() {
        return laiXuatThang;
    }
}
