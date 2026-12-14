package DE_THAM_KHAO_2.Cau_2;

public abstract class NhanSu implements INhanSu {

    public NhanSu(int maNS, String hoTen, int namSinh) {
        this.maNS = maNS;
        this.hoTen = hoTen;
        this.namSinh = namSinh;
    }

    private int maNS;
    private String hoTen;
    private int namSinh;

    @Override
    public int getMaNS() {
        return maNS;
    }

    public void setMaNS(int maNS) {
        this.maNS = maNS;
    }

    public String getHoTen() {
        return hoTen;
    }

    public void setHoTen(String hoTen) {
        this.hoTen = hoTen;
    }

    public int getNamSinh() {
        return namSinh;
    }

    public void setNamSinh(int namSinh) {
        this.namSinh = namSinh;
    }

    @Override
    public abstract double tinhLuong();

}
