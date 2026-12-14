package bay_bai_tap_tham_khao.De_1.Cau_2;

public class HocQuaVideo extends HoSoHocTap {
    @Override
    public String toString() {
        return "HoSoHocTap[maHocVien=" + getMaHocVien()
                + ", tenHocVien=" + getTenHocVien()
                + ", khoa=" + getKhoa()
                + ", ngayHoc=" + getNgayHoc()
                + ", chiSo=" + chiSoChuyenCan()
                + ", loai=VIDEO]";
    }

    public HocQuaVideo(String maHocVien, String tenHocVien, String khoa, String ngayHoc, String maThietBi,
            double soGioVideo, double soGioLuyenTap) {
        super(maHocVien, tenHocVien, khoa, ngayHoc);
        this.maThietBi = maThietBi;
        this.soGioVideo = soGioVideo;
        this.soGioLuyenTap = soGioLuyenTap;
    }

    @Override
    public double chiSoChuyenCan() {
        return (soGioVideo + soGioLuyenTap) / 2;
    }

    private String maThietBi;
    private double soGioVideo;
    private double soGioLuyenTap;

    public String getMaThietBi() {
        return maThietBi;
    }

    public void setMaThietBi(String maThietBi) {
        this.maThietBi = maThietBi;
    }

    public double getSoGioVideo() {
        return soGioVideo;
    }

    public void setSoGioVideo(double soGioVideo) {
        this.soGioVideo = soGioVideo;
    }

    public double getSoGioLuyenTap() {
        return soGioLuyenTap;
    }

    public void setSoGioLuyenTap(double soGioLuyenTap) {
        this.soGioLuyenTap = soGioLuyenTap;
    }

}
