package De_3_v2.Cau_2;

public class LanhDao extends ThiSinh {
    @Override
    public Double tinhDiemTrungBinh() {
        double dtb = (diemThiTinHocVanPhong + diemLyLuanChinhTri) / 2;
        return dtb;
    }

    @Override
    public Boolean xetTrungTuyen() {
        if (tinhDiemTrungBinh() > 8) {
            return true;
        }
        return false;
    }

    public LanhDao(String hoVaTen, int soCMND, String diaChi, double diemThiTinHocVanPhong, double diemLyLuanChinhTri) {
        super(hoVaTen, soCMND, diaChi);
        this.diemThiTinHocVanPhong = diemThiTinHocVanPhong;
        this.diemLyLuanChinhTri = diemLyLuanChinhTri;
    }

    private double diemThiTinHocVanPhong;
    private double diemLyLuanChinhTri;

    public double getDiemThiTinHocVanPhong() {
        return diemThiTinHocVanPhong;
    }

    public void setDiemThiTinHocVanPhong(double diemThiTinHocVanPhong) {
        this.diemThiTinHocVanPhong = diemThiTinHocVanPhong;
    }

    public double getDiemLyLuanChinhTri() {
        return diemLyLuanChinhTri;
    }

    public void setDiemLyLuanChinhTri(double diemLyLuanChinhTri) {
        this.diemLyLuanChinhTri = diemLyLuanChinhTri;
    }

    @Override
    public void xemThongTin() {
        if (xetTrungTuyen()) {
            System.out.printf("%-22s %-12s %-20s %-10s %-20s%n",
                    getHoVaTen(),
                    getSoCMND(),
                    getDiaChi(),
                    tinhDiemTrungBinh(),
                    "Lãnh đạo");
        }
    }
}
