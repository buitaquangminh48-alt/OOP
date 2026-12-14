package De_1_v3.Cau_2;

public class ThucPham extends SanPham {

    @Override
    public int TinhGiaBan() {
        return (int) (getGiaNhap() * 1.5);
    }

    public ThucPham(int maSo, String tenSanPham, int giaNhap) {
        super(maSo, tenSanPham, giaNhap);
    }

    @Override
    public String toString() {
        return "ThucPham [Mã số: " + getMaSo() + ", Tên sản phẩm: " + getTenSanPham() + ", Giá nhập: " + getGiaNhap()
                + ", Giá bán: " + TinhGiaBan() + "]";
    }

}
