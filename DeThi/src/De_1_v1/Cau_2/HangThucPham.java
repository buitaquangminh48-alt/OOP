package De_1_v1.Cau_2;

import java.text.SimpleDateFormat;
import java.util.Date;

public class HangThucPham extends HangHoa {
    @Override
    public String toString() {
        SimpleDateFormat sdf = new SimpleDateFormat("dd/MM/yyyy");

        return "Ma hang: " + getMaHang()
                + ", Ten hang: " + getTenHang()
                + ", Don gia: " + getDonGia()
                + ", So luong ton: " + getSoLuongTon()
                + ", Ngay san xuat: " + sdf.format(ngaySanXuat)
                + ", Ngay het han: " + sdf.format(ngayHetHan)
                + ", Thue VAT: " + tinhTienThueVAT()
                + ", Danh gia: " + danhGiaMucDoBanChay();
    }

    @Override
    public String danhGiaMucDoBanChay() {
        if (getSoLuongTon() < 10) {
            return "Ban chay";
        } else {
            return "Binh thuong";
        }
    }

    @Override
    public double tinhTienThueVAT() {
        return 0.05 * getDonGia() * getSoLuongTon();
    }

    public HangThucPham(String maHang, String tenHang, double donGia, int soLuongTon, Date ngaySanXuat,
            Date ngayHetHan) {
        super(maHang, tenHang, donGia, soLuongTon);
        this.ngaySanXuat = ngaySanXuat;
        this.ngayHetHan = ngayHetHan;
    }

    private Date ngaySanXuat;
    private Date ngayHetHan;

    public Date getNgaySanXuat() {
        return ngaySanXuat;
    }

    public void setNgaySanXuat(Date ngaySanXuat) {
        this.ngaySanXuat = ngaySanXuat;
    }

    public Date getNgayHetHan() {
        return ngayHetHan;
    }

    public void setNgayHetHan(Date ngayHetHan) {
        this.ngayHetHan = ngayHetHan;
    }

}
