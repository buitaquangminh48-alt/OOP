package On_tap.De_1.Cau_1;

import java.util.Scanner;

public class Demo {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        Magazine[] magazines = new Magazine[2];

        // Nhập và khởi tạo 2 đối tượng
        for (int i = 0; i < magazines.length; i++) {
            System.out.println("\nMagazine " + (i + 1));

            System.out.print("ID: ");
            String id = sc.nextLine();

            System.out.print("Name: ");
            String name = sc.nextLine();

            System.out.print("Publisher: ");
            String publisher = sc.nextLine();

            System.out.print("Issue number: ");
            int issueNumber = Integer.parseInt(sc.nextLine());

            magazines[i] = new Magazine(
                    id, name, publisher, issueNumber);
        }

        // In thông tin
        System.out.println("\n===== MAGAZINE LIST =====");
        for (Magazine magazine : magazines) {
            System.out.println(magazine);
        }

        sc.close();
    }
}