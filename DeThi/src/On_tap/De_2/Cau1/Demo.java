package On_tap.De_2.Cau1;

import java.util.Scanner;

public class Demo {
    public static void main(String[] args) {
        // Electronic electronic1 = new Electronic("P01", "May giat", 1000, 200);
        // Electronic electronic2 = new Electronic("P02", "May lanh", 1200, 150);

        // System.out.println(electronic1.toString());
        // System.out.println(electronic2.toString());

        // Nâng cấp thêm chút cho đỡ chán
        Scanner sc = new Scanner(System.in);
        Electronic[] electronics = new Electronic[2];

        for (int i = 0; i < electronics.length; i++) {
            System.out.print("Input ma SP: ");
            String id = sc.nextLine();

            System.out.print("Input ten SP:");
            String name = sc.nextLine();

            System.out.print("Input gia SP: ");
            double price = Double.parseDouble(sc.nextLine());

            System.out.print("Input thoi gian bao hanh: ");
            int warranty = Integer.parseInt(sc.nextLine());

            electronics[i] = new Electronic(id, name, price, warranty);
        }

        for (Electronic electronic : electronics) {
            System.out.println(electronic.toString());
        }

        sc.close();
    }
}
