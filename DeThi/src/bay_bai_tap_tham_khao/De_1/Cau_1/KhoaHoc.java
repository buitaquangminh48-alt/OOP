package bay_bai_tap_tham_khao.De_1.Cau_1;

public class KhoaHoc {
    @Override
    public String toString() {
        return "KhoaHoc [tenKhoaHoc=" + tenKhoaHoc + ", giangVien=" + giangVien + ", soHocVien=" + soHocVien + "]";
    }

    public KhoaHoc(String tenKhoaHoc, String giangVien, int soHocVien) {
        this.tenKhoaHoc = tenKhoaHoc;
        this.giangVien = giangVien;
        this.soHocVien = soHocVien;
    }

    private String tenKhoaHoc;
    private String giangVien;
    private int soHocVien;

    public String getTenKhoaHoc() {
        return tenKhoaHoc;
    }

    public void setTenKhoaHoc(String tenKhoaHoc) {
        this.tenKhoaHoc = tenKhoaHoc;
    }

    public String getGiangVien() {
        return giangVien;
    }

    public void setGiangVien(String giangVien) {
        this.giangVien = giangVien;
    }

    public int getSoHocVien() {
        return soHocVien;
    }

    public void setSoHocVien(int soHocVien) {
        this.soHocVien = soHocVien;
    }
}
