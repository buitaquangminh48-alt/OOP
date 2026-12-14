package De_1_v3.Cau_2;

public class SanPhamFactory {
    public static SanPham getSanPham(String type, int MaSo, String TenSanPham, int GiaNhap) {
        if (type.equalsIgnoreCase("ThucPham")) {
            return new ThucPham(MaSo, TenSanPham, GiaNhap);
        }

        if (type.equalsIgnoreCase("MyPham")) {
            return new MyPham(MaSo, TenSanPham, GiaNhap);
        }

        return null;
    }
}
