package bay_bai_tap_tham_khao.De_1.Cau_2;

public class BuoiHoc {
    public BuoiHoc(String thoiDiem, String tenLop, double soGio) {
        this.thoiDiem = thoiDiem;
        this.tenLop = tenLop;
        this.soGio = soGio;
    }

    private String thoiDiem;
    private String tenLop;
    private double soGio;

    public String getThoiDiem() {
        return thoiDiem;
    }

    public void setThoiDiem(String thoiDiem) {
        this.thoiDiem = thoiDiem;
    }

    public String getTenLop() {
        return tenLop;
    }

    public void setTenLop(String tenLop) {
        this.tenLop = tenLop;
    }

    public double getSoGio() {
        return soGio;
    }

    public void setSoGio(double soGio) {
        this.soGio = soGio;
    }
}
