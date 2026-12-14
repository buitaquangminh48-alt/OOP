package DE_THAM_KHAO_2.Cau_2;

import java.text.DecimalFormat;

public class KyThuatVien extends NhanSu {
    @Override
    public String toString() {
        DecimalFormat df = new DecimalFormat();

        return "Mã nhân sự: " + getMaNS()
                + " | Họ tên: " + getHoTen()
                + " | Năm sinh " + getNamSinh()
                + " | Số xét nghiệm: " + soXetNghiem
                + " | Lương: " + df.format(tinhLuong());
    }

    @Override
    public double tinhLuong() {
        return 6000000 + soXetNghiem * 50000;
    }

    public KyThuatVien(int maNS, String hoTen, int namSinh, int soXetNghiem) {
        super(maNS, hoTen, namSinh);
        this.soXetNghiem = soXetNghiem;
    }

    private int soXetNghiem;

    public int getSoXetNghiem() {
        return soXetNghiem;
    }

    public void setSoXetNghiem(int soXetNghiem) {
        this.soXetNghiem = soXetNghiem;
    }

}
