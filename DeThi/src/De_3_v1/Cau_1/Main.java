package De_3_v1.Cau_1;

public class Main {
    public static void main(String[] args) throws Exception {
        SanPham sanPham1 = new SanPham("SP01", "Banh Oreo", 45000, 5);
        SanPham sanPham2 = new SanPham("SP02", "Sua tuoi", 35000, 10);

        System.out.println(sanPham1.toString());
        System.out.println(sanPham2.toString());

        SanPham sp = new SanPham("SP03", "Nuoc suoi", 10000, 5);

        sp.setDonGia(0);

        System.out.println(sp.getDonGia());
    }
}
