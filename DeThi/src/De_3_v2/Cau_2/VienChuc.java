package De_3_v2.Cau_2;

public class VienChuc extends ThiSinh {
    @Override
    public Boolean xetTrungTuyen() {
        if (tinhDiemTrungBinh() > 6) {
            return true;
        }
        return false;
    }

    private double diemThiTinHocVanPhong;
    private double diemQuanLyNhaNuoc;

    public VienChuc(String hoVaTen, int soCMND, String diaChi, double diemThiTinHocVanPhong, double diemQuanLyNhaNuoc) {
        super(hoVaTen, soCMND, diaChi);
        this.diemThiTinHocVanPhong = diemThiTinHocVanPhong;
        this.diemQuanLyNhaNuoc = diemQuanLyNhaNuoc;
    }

    public double getDiemThiTinHocVanPhong() {
        return diemThiTinHocVanPhong;
    }

    public void setDiemThiTinHocVanPhong(double diemThiTinHocVanPhong) {
        this.diemThiTinHocVanPhong = diemThiTinHocVanPhong;
    }

    public double getDiemQuanLyNhaNuoc() {
        return diemQuanLyNhaNuoc;
    }

    public void setDiemQuanLyNhaNuoc(double diemQuanLyNhaNuoc) {
        this.diemQuanLyNhaNuoc = diemQuanLyNhaNuoc;
    }

    @Override
    public Double tinhDiemTrungBinh() {
        double dtb = (diemQuanLyNhaNuoc + diemThiTinHocVanPhong) / 2;
        return dtb;
    }

    @Override
    public void xemThongTin() {
        if (xetTrungTuyen()) {
            System.out.printf("%-22s %-12s %-20s %-10s %-20s%n",
                    getHoVaTen(),
                    getSoCMND(),
                    getDiaChi(),
                    tinhDiemTrungBinh(),
                    "Viên chức");
        }
    }
}
