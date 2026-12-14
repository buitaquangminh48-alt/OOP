package De_3_v2.Cau_2;

public class NhanVienHopDong extends ThiSinh {

    @Override
    public Boolean xetTrungTuyen() {
        if (tinhDiemTrungBinh() > 5) {
            return true;
        }
        return false;
    }

    public NhanVienHopDong(String hoVaTen, int soCMND, String diaChi, double diemThiTinHocVanPhong) {
        super(hoVaTen, soCMND, diaChi);
        this.diemThiTinHocVanPhong = diemThiTinHocVanPhong;
    }

    @Override
    public Double tinhDiemTrungBinh() {
        Double dtb = diemThiTinHocVanPhong;
        return dtb;
    }

    private double diemThiTinHocVanPhong;

    public double getDiemThiTinHocVanPhong() {
        return diemThiTinHocVanPhong;
    }

    public void setDiemThiTinHocVanPhong(double diemThiTinHocVanPhong) {
        this.diemThiTinHocVanPhong = diemThiTinHocVanPhong;
    }

    @Override
    public void xemThongTin() {
        if (xetTrungTuyen()) {
            System.out.printf("%-22s %-12s %-20s %-10s %-20s%n",
                    getHoVaTen(),
                    getSoCMND(),
                    getDiaChi(),
                    tinhDiemTrungBinh(),
                    "Nhân viên hợp đồng");
        }
    }

}
