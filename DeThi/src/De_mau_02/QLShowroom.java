package De_mau_02;

import java.text.DecimalFormat;
import java.util.ArrayList;
import java.util.Scanner;

public class QLShowroom {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Nhập số loại xe: ");
        int n = Integer.parseInt(sc.nextLine());
        while (n <= 0) {
            System.out.print("Số loại xe phải lớn hơn 0! Nhập lại: ");
            n = Integer.parseInt(sc.nextLine());
        }
        ArrayList<Car> lstCar = new ArrayList<>();
        Showroom showroom = new Showroom("Showroom A", lstCar);

        for (int i = 0; i < n; i++) {
            System.out.println("Nhập loại xe thứ " + (i + 1));

            System.out.print("Nhập tên loại xe: ");
            String name = sc.nextLine();

            System.out.print("Nhập số lượng: ");
            int quantity = Integer.parseInt(sc.nextLine());

            System.out.print("Nhập giá: ");
            double price = Double.parseDouble(sc.nextLine());

            showroom.addCar(name, quantity, price);
        }

        DecimalFormat df = new DecimalFormat();

        System.out.println("-----------Danh Sach Nong San Trong Cua Hang-------------");
        for (Car car : lstCar) {
            System.out.println(car);
        }

        System.out.println("Tổng: " + df.format(showroom.tongToanBoGiaTri()));
        sc.close();

    }
}
