package De_1_v1.Cau_2;

public class HangDienMay extends HangHoa {
    @Override
    public String toString() {

        return "Ma hang: " + getMaHang()
                + ", Ten hang: " + getTenHang()
                + ", Don gia: " + getDonGia()
                + ", So luong ton: " + getSoLuongTon()
                + ", Thoi gian bao hanh: " + getThoiGianBaoHanh()
                + ", Thue VAT: " + tinhTienThueVAT()
                + ", Danh gia: " + danhGiaMucDoBanChay();
    }

    @Override
    public String danhGiaMucDoBanChay() {
        if (getSoLuongTon() < 5) {
            return "Ban chay";
        } else {
            return "Binh thuong";
        }
    }

    @Override
    public double tinhTienThueVAT() {
        return 0.1 * getDonGia() * getSoLuongTon();
    }

    public HangDienMay(String maHang, String tenHang, double donGia, int soLuongTon, int thoiGianBaoHanh,
            int congSuat) {
        super(maHang, tenHang, donGia, soLuongTon);
        this.thoiGianBaoHanh = thoiGianBaoHanh;
        this.congSuat = congSuat;
    }

    private int thoiGianBaoHanh;
    private int congSuat;

    public int getThoiGianBaoHanh() {
        return thoiGianBaoHanh;
    }

    public void setThoiGianBaoHanh(int thoiGianBaoHanh) {
        this.thoiGianBaoHanh = thoiGianBaoHanh;
    }

    public int getCongSuat() {
        return congSuat;
    }

    public void setCongSuat(int congSuat) {
        this.congSuat = congSuat;
    }

}
