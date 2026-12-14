package bay_bai_tap_tham_khao.De_1.Cau_2;

public abstract class HoSoHocTap {

    public HoSoHocTap(String maHocVien, String tenHocVien, String khoa, String ngayHoc) {
        this.maHocVien = maHocVien;
        this.tenHocVien = tenHocVien;
        this.khoa = khoa;
        this.ngayHoc = ngayHoc;
    }

    private String maHocVien;
    private String tenHocVien;
    private String khoa;
    private String ngayHoc;

    public String getMaHocVien() {
        return maHocVien;
    }

    public void setMaHocVien(String maHocVien) {
        this.maHocVien = maHocVien;
    }

    public String getTenHocVien() {
        return tenHocVien;
    }

    public void setTenHocVien(String tenHocVien) {
        this.tenHocVien = tenHocVien;
    }

    public String getKhoa() {
        return khoa;
    }

    public void setKhoa(String khoa) {
        this.khoa = khoa;
    }

    public String getNgayHoc() {
        return ngayHoc;
    }

    public void setNgayHoc(String ngayHoc) {
        this.ngayHoc = ngayHoc;
    }

    public abstract double chiSoChuyenCan();
}
