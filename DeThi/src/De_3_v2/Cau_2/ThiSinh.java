package De_3_v2.Cau_2;

public abstract class ThiSinh {
    public ThiSinh(String hoVaTen, int soCMND, String diaChi) {
        this.hoVaTen = hoVaTen;
        this.soCMND = soCMND;
        this.diaChi = diaChi;
    }

    private String hoVaTen;
    private final int soCMND;
    private String diaChi;

    public String getHoVaTen() {
        return hoVaTen;
    }

    public void setHoVaTen(String hoVaTen) {
        this.hoVaTen = hoVaTen;
    }

    public int getSoCMND() {
        return soCMND;
    }

    public String getDiaChi() {
        return diaChi;
    }

    public void setDiaChi(String diaChi) {
        this.diaChi = diaChi;
    }

    public abstract Double tinhDiemTrungBinh();

    public abstract Boolean xetTrungTuyen();

    public abstract void xemThongTin();
}
