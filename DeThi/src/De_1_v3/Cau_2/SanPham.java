package De_1_v3.Cau_2;

public abstract class SanPham {
    public SanPham(int maSo, String tenSanPham, int giaNhap) {
        MaSo = maSo;
        TenSanPham = tenSanPham;
        GiaNhap = giaNhap;
    }

    private int MaSo;
    private String TenSanPham;
    private int GiaNhap;

    public abstract int TinhGiaBan();

    public int getMaSo() {
        return MaSo;
    }

    public void setMaSo(int maSo) {
        MaSo = maSo;
    }

    public String getTenSanPham() {
        return TenSanPham;
    }

    public void setTenSanPham(String tenSanPham) {
        TenSanPham = tenSanPham;
    }

    public int getGiaNhap() {
        return GiaNhap;
    }

    public void setGiaNhap(int giaNhap) {
        GiaNhap = giaNhap;
    }
}
