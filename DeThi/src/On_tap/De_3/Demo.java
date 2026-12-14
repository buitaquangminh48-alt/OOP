package On_tap.De_3;

import java.util.ArrayList;
import java.util.Scanner;

public class Demo {
    public static void main(String[] args) {
        // Kiểu 1: kiểu khởi tạo object thông thường
        Manager manager1 = new Manager("M01", "Cac", 1000, 200);
        Manager manager2 = new Manager("M02", "Lon", 1200, 150);

        System.out.println("Kiểu 1: kiểu khởi tạo object thông thường");
        System.out.println(manager1.toString());
        System.out.println(manager2.toString());

        // Kiểu 2: kiểu khởi tạo sử dụng mảng
        Manager[] managers = new Manager[2];

        managers[0] = new Manager("M03", "Vu", 2000, 300);
        managers[1] = new Manager("M04", "Dit", 1500, 250);

        System.out.println("Kiểu 2: kiểu khởi tạo sử dụng mảng");
        for (Manager manager : managers) {
            System.out.println(manager);
        }

        // Kiểu 3: kiểu khởi tạo sử dụng ArrayList
        ArrayList<Manager> managers2 = new ArrayList<>();

        managers2.add(new Manager("M05", "Moi", 1400, 300));
        managers2.add(new Manager("M06", "Luoi", 1700, 180));

        System.out.println("Kiểu 3: kiểu khởi tạo sử dụng ArrayList");
        for (Manager manager : managers2) {
            System.out.println(manager);
        }

        // Kiểu 4: kiểu khởi tạo bằng cách nhập bàn phím
        Scanner sc = new Scanner(System.in);
        Manager[] managers3 = new Manager[2];

        for (int i = 0; i < managers3.length; i++) {
            System.out.print("Input id: ");
            String id = sc.nextLine();

            System.out.print("Input name: ");
            String name = sc.nextLine();

            System.out.print("Input base salary: ");
            double baseSalary = Double.parseDouble(sc.nextLine());

            System.out.print("Input allowance: ");
            double allowance = Double.parseDouble(sc.nextLine());

            managers3[i] = new Manager(id, name, baseSalary, allowance);
        }

        System.out.println("Kiểu 4: kiểu khởi tạo bằng cách nhập bàn phím");
        for (Manager manager : managers3) {
            System.out.println(manager);
        }

        sc.close();
    }
}
