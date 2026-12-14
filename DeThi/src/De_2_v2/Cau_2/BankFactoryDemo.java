package De_2_v2.Cau_2;

import java.util.Scanner;

public class BankFactoryDemo {
    public static void main(String[] args) throws IllegalArgumentException {
        Scanner sc = new Scanner(System.in);

        System.out.println("nhap so luong bank: ");
        int n = Integer.parseInt(sc.nextLine());
        while (n <= 0) {
            System.out.println("Nhap lai so luong bank: ");
            n = Integer.parseInt(sc.nextLine());
        }

        for (int i = 0; i < n; i++) {
            System.out.println("nhap bank type (tpbank/vietcombank): ");
            String bankType = sc.nextLine();
            System.out.println("nhap so tien vay: ");
            double soTienVay = Double.parseDouble(sc.nextLine());

            System.out.println("nhap so thang: ");
            int soThang = Integer.parseInt(sc.nextLine());

            IBank bank = BankFactory.getBank(bankType);

            if (bank != null) {
                System.out.println("Ngan hang: " + bank.getNameBank());
                bank.tkTienLai(soTienVay, soThang);
            } else {
                System.out.println("Loai ngan hang khong hop le, nhap lai!");
                i -= 1;
            }
        }
        sc.close();
    }
}
