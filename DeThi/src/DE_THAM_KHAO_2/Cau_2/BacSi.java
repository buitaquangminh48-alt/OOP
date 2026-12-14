package DE_THAM_KHAO_2.Cau_2;

import java.text.DecimalFormat;

public class BacSi extends NhanSu {
    @Override
    public String toString() {
        DecimalFormat df = new DecimalFormat();

        return "Mã nhân sự: " + getMaNS()
                + " | Họ tên: " + getHoTen()
                + " | Năm sinh " + getNamSinh()
                + " | Chuyên khoa: " + chuyenKhoa
                + " | Số ca phẫu thuật: " + soCaPhauThuat
                + " | Lương: " + df.format(tinhLuong());
    }

    @Override
    public double tinhLuong() {
        return 10000000 + soCaPhauThuat * 500000;
    }

    public BacSi(int maNS, String hoTen, int namSinh, String chuyenKhoa, int soCaPhauThuat) {
        super(maNS, hoTen, namSinh);
        this.chuyenKhoa = chuyenKhoa;
        this.soCaPhauThuat = soCaPhauThuat;
    }

    private String chuyenKhoa;
    private int soCaPhauThuat;

    public String getChuyenKhoa() {
        return chuyenKhoa;
    }

    public void setChuyenKhoa(String chuyenKhoa) {
        this.chuyenKhoa = chuyenKhoa;
    }

    public int getSoCaPhauThuat() {
        return soCaPhauThuat;
    }

    public void setSoCaPhauThuat(int soCaPhauThuat) {
        this.soCaPhauThuat = soCaPhauThuat;
    }
}
