package DE_THAM_KHAO_2.Cau_1;

import java.util.ArrayList;
import java.util.Scanner;

public class QLPharmacy {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Nhập số loại thuốc: ");
        int n = Integer.parseInt(sc.nextLine());
        ArrayList<Medicine> medicines = new ArrayList<>();
        Pharmacy pharmacy = new Pharmacy("Kho A", medicines);

        for (int i = 0; i < n; i++) {
            System.out.print("Nhập tên thuốc: ");
            String name = sc.nextLine();

            System.out.print("Nhập số lượng tồn kho: ");
            int quantity = Integer.parseInt(sc.nextLine());

            System.out.print("Nhập giá thuốc: ");
            double price = Double.parseDouble(sc.nextLine());

            pharmacy.addMedicine(name, quantity, price);
        }

        for (Medicine medicine : pharmacy.getLstMedicine()) {
            System.out.println(medicine);
        }

        System.out.println("Tổng giá trị tồn kho: " + pharmacy.calculateTotalValue());
        sc.close();
    }
}
