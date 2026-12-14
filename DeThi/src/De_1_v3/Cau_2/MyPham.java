package De_1_v3.Cau_2;

public class MyPham extends SanPham {

    @Override
    public int TinhGiaBan() {
        double fee = getGiaNhap();
        if (fee > 200000) {
            return (int) (1.3 * getGiaNhap());
        } else {
            return (int) (1.2 * getGiaNhap());
        }
    }

    public MyPham(int maSo, String tenSanPham, int giaNhap) {
        super(maSo, tenSanPham, giaNhap);
    }

    @Override
    public String toString() {
        return "MyPham [Mã số: " + getMaSo() + ", Tên sản phẩm: " + getTenSanPham() + ", Giá nhập: " + getGiaNhap()
                + ", Giá bán: " + TinhGiaBan() + "]";
    }

}
