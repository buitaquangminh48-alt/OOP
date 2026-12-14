package De_1_v3.Cau_2;

import java.util.ArrayList;
import java.util.Scanner;

public class Test {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);
        ArrayList<SanPham> ds = new ArrayList<>();

        System.out.print("Nhập số lượng sản phẩm: ");
        int n = Integer.parseInt(sc.nextLine());

        for (int i = 0; i < n; i++) {
            System.out.println("Sản phẩm thứ " + (i + 1));

            System.out.print("Nhập loại sản phẩm: ");
            String type = sc.nextLine();

            System.out.print("Nhập mã số: ");
            int maSo = Integer.parseInt(sc.nextLine());

            System.out.print("Nhập tên sản phẩm: ");
            String ten = sc.nextLine();

            System.out.print("Nhập giá nhập: ");
            int giaNhap = Integer.parseInt(sc.nextLine());

            SanPham sp = SanPhamFactory.getSanPham(
                    type, maSo, ten, giaNhap);

            if (sp == null) {
                System.out.println("Loại sản phẩm không hợp lệ!");
            } else {
                ds.add(sp);
            }
        }

        for (SanPham sp : ds) {
            System.out.println(sp);
        }
        sc.close();
    }
}
