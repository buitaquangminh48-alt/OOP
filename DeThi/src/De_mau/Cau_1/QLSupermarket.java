package De_mau.Cau_1;

import java.text.DecimalFormat;
import java.util.ArrayList;
import java.util.Scanner;

public class QLSupermarket {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.println("nhap so luong loai thuoc: ");
        int n = Integer.parseInt(sc.nextLine());
        while (n <= 0) {
            System.out.println("so luong loai thuoc phai > 0!");
            System.out.println("nhap lai so luong loai thuoc: ");
            n = Integer.parseInt(sc.nextLine());
        }
        ArrayList<Product> products = new ArrayList<>();
        Supermarket supermarket = new Supermarket("super market a", products);
        for (int i = 0; i < n; i++) {
            System.out.println("nhap ten sp: ");
            String name = sc.nextLine();

            System.out.println("nhap so luong: ");
            int quantity = Integer.parseInt(sc.nextLine());

            System.out.println("nhap gia: ");
            double price = Double.parseDouble(sc.nextLine());
            supermarket.addProduct(name, quantity, price);
        }
        System.out.println(
                "-----------Danh Sach San Pham Trong Sieu " + supermarket.getSupermarketName() + "-------------");
        for (Product product : products) {
            System.out.println(product);
        }
        DecimalFormat df = new DecimalFormat();
        System.out.println("Tong: " + df.format(supermarket.tinhTongGia()));
        sc.close();
    }
}
