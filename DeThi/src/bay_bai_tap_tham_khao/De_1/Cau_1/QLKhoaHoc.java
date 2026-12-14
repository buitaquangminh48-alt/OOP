package bay_bai_tap_tham_khao.De_1.Cau_1;

import java.util.ArrayList;
import java.util.Scanner;

public class QLKhoaHoc {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("nhap so khoa hoc: ");
        int n = Integer.parseInt(sc.nextLine());
        while (n <= 0) {
            System.out.println("so luong khoa hoc phai lon 0! nhap lai: ");
            n = Integer.parseInt(sc.nextLine());
        }
        ArrayList<KhoaHoc> khoaHocs = new ArrayList<>();
        for (int i = 0; i < n; i++) {
            System.out.println("chon loai khoa hoc (1 - khoa hoc thong thuong, 2 - khoa hoc co chung chi): ");
            int loai = Integer.parseInt(sc.nextLine());
            if (loai == 1) {
                System.out.println("nhap ten khoa hoc");
                String tenKhoaHoc = sc.nextLine();

                System.out.println("nhap ten giang vien: ");
                String giangVien = sc.nextLine();

                System.out.println("nhap so hoc vien: ");
                int soHocVien = Integer.parseInt(sc.nextLine());
                khoaHocs.add(new KhoaHoc(tenKhoaHoc, giangVien, soHocVien));
            } else if (loai == 2) {
                System.out.println("nhap ten khoa hoc");
                String tenKhoaHoc = sc.nextLine();

                System.out.println("nhap ten giang vien: ");
                String giangVien = sc.nextLine();

                System.out.println("nhap so hoc vien: ");
                int soHocVien = Integer.parseInt(sc.nextLine());

                System.out.println("nhap don vi cap: ");
                String donViCap = sc.nextLine();

                System.out.println("nhap thoi han: ");
                int thoiHan = Integer.parseInt(sc.nextLine());
                khoaHocs.add(new KhoaHocCoChungChi(tenKhoaHoc, giangVien, soHocVien, donViCap, thoiHan));
            } else {
                System.out.println("loai khoa hoc ko hop le, nhap lai!");
                i -= 1;
            }
        }
        double hocVienTrungBinh = 0;
        for (KhoaHoc k : khoaHocs) {
            System.out.println(k);
            hocVienTrungBinh += k.getSoHocVien();
        }
        hocVienTrungBinh /= khoaHocs.size();
        System.out.println("so hoc vien trung binh cua cac khoa hoc la: " + hocVienTrungBinh);
        sc.close();
    }
}
