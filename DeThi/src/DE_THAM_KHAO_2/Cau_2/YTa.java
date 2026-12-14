package DE_THAM_KHAO_2.Cau_2;

import java.text.DecimalFormat;

public class YTa extends NhanSu {
    @Override
    public String toString() {
        DecimalFormat df = new DecimalFormat();

        return "Mã nhân sự: " + getMaNS()
                + " | Họ tên: " + getHoTen()
                + " | Năm sinh " + getNamSinh()
                + " | Số ca trực: " + soCaTruc
                + " | Lương: " + df.format(tinhLuong());
    }

    @Override
    public double tinhLuong() {
        return 7000000 + soCaTruc * 200000;
    }

    public YTa(int maNS, String hoTen, int namSinh, int soCaTruc) {
        super(maNS, hoTen, namSinh);
        this.soCaTruc = soCaTruc;
    }

    private int soCaTruc;

    public int getSoCaTruc() {
        return soCaTruc;
    }

    public void setSoCaTruc(int soCaTruc) {
        this.soCaTruc = soCaTruc;
    }

}
