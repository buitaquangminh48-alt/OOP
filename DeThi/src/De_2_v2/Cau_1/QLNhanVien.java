package De_2_v2.Cau_1;

import java.util.ArrayList;
import java.util.Scanner;

public class QLNhanVien {

    public static Manager inputManager(Scanner sc) {
        System.out.println("nhap ma nv: ");
        String manv = sc.nextLine();

        System.out.println("nhap ten nv: ");
        String name = sc.nextLine();

        System.out.println("nhap ngay thang nam sinh: ");
        String ngaysinh = sc.nextLine();

        System.out.println("nhap dia chi");
        String diachi = sc.nextLine();

        System.out.println("nhap he so luong: ");
        double heSoLuong = Double.parseDouble(sc.nextLine());

        System.out.println("nhap ngay bat dau lam: ");
        int ngayBatDauLam = Integer.parseInt(sc.nextLine());

        return new Manager(manv, name, ngaysinh, diachi, heSoLuong, ngayBatDauLam);
    }

    public static Programmer inpuProgrammer(Scanner sc) {
        System.out.println("nhap ma nv: ");
        String manv = sc.nextLine();

        System.out.println("nhap ten nv: ");
        String name = sc.nextLine();

        System.out.println("nhap ngay thang nam sinh: ");
        String ngaysinh = sc.nextLine();

        System.out.println("nhap dia chi");
        String diachi = sc.nextLine();

        System.out.println("nhap he so luong: ");
        double heSoLuong = Double.parseDouble(sc.nextLine());

        System.out.println("nhap ngay bat dau lam: ");
        int ngayBatDauLam = Integer.parseInt(sc.nextLine());

        System.out.println("nhap tien overtime: ");
        double overtime = Double.parseDouble(sc.nextLine());
        return new Programmer(manv, name, ngaysinh, diachi, heSoLuong, ngayBatDauLam, overtime);
    }

    public static Designer inputDesigner(Scanner sc) {
        System.out.println("nhap ma nv: ");
        String manv = sc.nextLine();

        System.out.println("nhap ten nv: ");
        String name = sc.nextLine();

        System.out.println("nhap ngay thang nam sinh: ");
        String ngaysinh = sc.nextLine();

        System.out.println("nhap dia chi");
        String diachi = sc.nextLine();

        System.out.println("nhap he so luong: ");
        double heSoLuong = Double.parseDouble(sc.nextLine());

        System.out.println("nhap ngay bat dau lam: ");
        int ngayBatDauLam = Integer.parseInt(sc.nextLine());

        System.out.println("nhap tien bonus: ");
        double bonus = Double.parseDouble(sc.nextLine());
        return new Designer(manv, name, ngaysinh, diachi, heSoLuong, ngayBatDauLam, bonus);
    }

    public static Tester inputTester(Scanner sc) {
        System.out.println("nhap ma nv: ");
        String manv = sc.nextLine();

        System.out.println("nhap ten nv: ");
        String name = sc.nextLine();

        System.out.println("nhap ngay thang nam sinh: ");
        String ngaysinh = sc.nextLine();

        System.out.println("nhap dia chi");
        String diachi = sc.nextLine();

        System.out.println("nhap he so luong: ");
        double heSoLuong = Double.parseDouble(sc.nextLine());

        System.out.println("nhap ngay bat dau lam: ");
        int ngayBatDauLam = Integer.parseInt(sc.nextLine());

        System.out.println("nhap tien error: ");
        double error = Double.parseDouble(sc.nextLine());
        return new Tester(manv, name, ngaysinh, diachi, heSoLuong, ngayBatDauLam, error);
    }

    public static void searchNhanVien(ArrayList<NhanVienVP> nhanViens, String keyword) {
        for (NhanVienVP nv : nhanViens) {
            if (nv.getName().toLowerCase().contains(keyword.toLowerCase())) {
                System.out.println(nv);
            }
        }
    }

    public static void sortNhanVien(ArrayList<NhanVienVP> nhanViens) {
        nhanViens.sort((n1, n2) -> Double.compare(n2.tinhLuong(), n1.tinhLuong()));
        int cnt = 1;
        double tongLuong = 0;
        System.out.printf("%-10s %-15s %-10s%n",
                "STT",
                "HoTen",
                "Luong");
        for (NhanVienVP nv : nhanViens) {
            System.out.printf("%-10s %-15s %-10s%n",
                    cnt,
                    nv.getName(),
                    nv.tinhLuong());
            tongLuong += nv.tinhLuong();
            cnt++;
        }
        System.out.println("Tong luong: " + tongLuong);
    }

    public static void main(String[] args) throws IllegalArgumentException {
        Scanner sc = new Scanner(System.in);
        ArrayList<NhanVienVP> nhanViens = new ArrayList<>();
        while (true) {
            System.out.println("\n========== menu ==========");
            System.out.println("1. them manager");
            System.out.println("2. them programmer");
            System.out.println("3. them designer");
            System.out.println("4. them tester");
            System.out.println("5. loc danh sach nhan vien chua ten nhap vao");
            System.out.println("6. in danh sach luong giam dan va tong luong phai tra");
            System.out.println("chon: ");
            try {
                int chon = Integer.parseInt(sc.nextLine());
                if (chon == 1) {
                    try {
                        nhanViens.add((inputManager(sc)));
                        System.out.println("them manager thanh cong!");
                    } catch (IllegalArgumentException e) {
                        System.out.println("du lieu ko hop le: " + e.getMessage());
                    }
                } else if (chon == 2) {
                    try {
                        nhanViens.add((inpuProgrammer(sc)));
                        System.out.println("them programmer thanh cong!");
                    } catch (IllegalArgumentException e) {
                        System.out.println("du lieu ko hop le: " + e.getMessage());
                    }
                } else if (chon == 3) {
                    try {
                        nhanViens.add((inputDesigner(sc)));
                        System.out.println("them designer thanh cong!");
                    } catch (IllegalArgumentException e) {
                        System.out.println("du lieu ko hop le: " + e.getMessage());
                    }
                } else if (chon == 4) {
                    try {
                        nhanViens.add((inputTester(sc)));
                        System.out.println("them tester thanh cong!");
                    } catch (IllegalArgumentException e) {
                        System.out.println("du lieu ko hop le: " + e.getMessage());
                    }
                } else if (chon == 5) {
                    System.out.println("nhap keyword: ");
                    String keyword = sc.nextLine();
                    searchNhanVien(nhanViens, keyword);
                } else if (chon == 6) {
                    sortNhanVien(nhanViens);
                } else if (chon == 0) {
                    return;
                } else {
                    System.out.println("du lieu ko hop le, nhap lai!");
                }
            } catch (Exception e) {
                // TODO: handle exception
                System.out.println("du lieu ko hop le: " + e.getMessage());
            }
        }
    }
}
