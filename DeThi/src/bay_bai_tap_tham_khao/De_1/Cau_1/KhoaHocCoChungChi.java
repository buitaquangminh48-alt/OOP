package bay_bai_tap_tham_khao.De_1.Cau_1;

public class KhoaHocCoChungChi extends KhoaHoc {

    @Override
    public String toString() {
        return "KhoaHocCoChungChi [tenKhoaHoc=" + getTenKhoaHoc() + ", giangVien=" + getGiangVien() + ", soHocVien="
                + getSoHocVien() + ", donViCap=" + donViCap + ", thoiHan=" + thoiHan + " thang]";
    }

    public KhoaHocCoChungChi(String tenKhoaHoc, String giangVien, int soHocVien, String donViCap, int thoiHan) {
        super(tenKhoaHoc, giangVien, soHocVien);
        this.donViCap = donViCap;
        this.thoiHan = thoiHan;
    }

    private String donViCap;
    private int thoiHan;

    public String getDonViCap() {
        return donViCap;
    }

    public void setDonViCap(String donViCap) {
        this.donViCap = donViCap;
    }

    public int getThoiHan() {
        return thoiHan;
    }

    public void setThoiHan(int thoiHan) {
        this.thoiHan = thoiHan;
    }

}
