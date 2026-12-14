package De_1_v1.Cau_1;

import java.util.Scanner;

public class Main {
    public static void main(String[] args) throws Exception {
        Scanner sc = new Scanner(System.in);
        PhanSo[] phanSos = new PhanSo[2];

        for (int i = 0; i < phanSos.length; i++) {
            System.out.println("Nhap phan so thu " + (i + 1));

            System.out.print("Nhap tu so: ");
            int tuSo = Integer.parseInt(sc.nextLine());

            System.out.print("Nhap mau so: ");
            int mauSo = Integer.parseInt(sc.nextLine());

            phanSos[i] = new PhanSo(tuSo, mauSo);
        }

        PhanSo ps1 = phanSos[0];
        PhanSo ps2 = phanSos[1];

        System.out.println("Phan so 1: " + ps1.toString());
        System.out.println("Phan so 2: " + ps2.toString());

        PhanSo ketqua;
        ketqua = ps1.cong(ps2);

        System.out
                .println("Phan so sau khi cong lai = " + ketqua.toString() + ", gia tri thuc = " + ketqua.giaTriThuc());
        sc.close();
    }
}
