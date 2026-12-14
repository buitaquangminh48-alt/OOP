package De_1_v1.Cau_2;

import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Date;
import java.util.Scanner;

public class Main {

    public static HangThucPham inputHangThucPham(Scanner sc) throws ParseException {
        System.out.print("Nhap ma hang: ");
        String maHang = sc.nextLine();

        System.out.print("Nhap ten hang: ");
        String tenHang = sc.nextLine();

        System.out.print("Nhap don gia: ");
        double donGia = Double.parseDouble(sc.nextLine());

        System.out.print("Nhap so luong ton kho: ");
        int soLuongTon = Integer.parseInt(sc.nextLine());

        SimpleDateFormat sdf = new SimpleDateFormat("dd/MM/yyyy");
        sdf.setLenient(false);

        System.out.print("Nhap ngay san suat (dd/MM/yyyy): ");
        Date ngaySanXuat = sdf.parse(sc.nextLine());

        System.out.print("Nhap ngay het han (dd/MM/yyyy): ");
        Date ngayHetHan = sdf.parse(sc.nextLine());

        return new HangThucPham(maHang, tenHang, donGia, soLuongTon, ngaySanXuat, ngayHetHan);
    }

    public static HangDienMay inputDienMay(Scanner sc) throws ParseException {
        System.out.print("Nhap ma hang: ");
        String maHang = sc.nextLine();

        System.out.print("Nhap ten hang: ");
        String tenHang = sc.nextLine();

        System.out.print("Nhap don gia: ");
        double donGia = Double.parseDouble(sc.nextLine());

        System.out.print("Nhap so luong ton kho: ");
        int soLuongTon = Integer.parseInt(sc.nextLine());

        System.out.print("Nhap thoi gian bao hanh: ");
        int thoiGianBaoHanh = Integer.parseInt(sc.nextLine());

        System.out.print("Nhap cong suat: ");
        int congSuat = Integer.parseInt(sc.nextLine());

        return new HangDienMay(maHang, tenHang, donGia, soLuongTon, thoiGianBaoHanh, congSuat);
    }

    // public static void outputHangThucPham(ArrayList<HangThucPham> hangThucPhams)
    // {
    // for (HangThucPham hangThucPham : hangThucPhams) {
    // System.out.println(hangThucPham);
    // }
    // }

    public static void outputHangHoa(ArrayList<HangHoa> hangHoas) {
        for (HangHoa hangHoa : hangHoas) {
            System.out.println(hangHoa);
        }
    }

    public static void locHangBanChay(ArrayList<HangHoa> hangHoas) {
        for (HangHoa hangHoa : hangHoas) {
            if (hangHoa.danhGiaMucDoBanChay().equals("Ban chay")) {
                System.out.println(hangHoa);
            }
        }
    }

    public static void main(String[] args) throws ParseException {

        Scanner sc = new Scanner(System.in);
        ArrayList<HangHoa> hangHoas = new ArrayList<>();
        // ArrayList<HangDienMay> hangDienMays = new ArrayList<>();

        int chon;
        while (true) {
            System.out.println("\n========== MENU ==========");
            System.out.println("1. Nhap hang thuc pham vao kho");
            System.out.println("2. Nhap hang dien may vao kho");
            System.out.println("3. Xuat danh sach toan bo hang hoa");
            System.out.println("4. Loc hang ban chay");
            System.out.println("0. Thoat");
            System.out.println("Chon: ");

            chon = Integer.parseInt(sc.nextLine());

            System.out.println();
            if (chon == 1) {
                try {
                    hangHoas.add(inputHangThucPham(sc));
                    System.out.println("Them hang thanh cong!");
                } catch (ParseException | NumberFormatException e) {
                    System.out.println("Du lieu khong hop le! Vui long nhap lai.");
                }
            } else if (chon == 2) {
                try {
                    hangHoas.add(inputDienMay(sc));
                    System.out.println("Them hang thanh cong!");
                } catch (NumberFormatException e) {
                    System.out.println("Du lieu khong hop le! Vui long nhap lai.");
                }
            } else if (chon == 3) {
                if (hangHoas.isEmpty()) {
                    System.out.println("Kho hang hien dang trong!");
                    return;
                } else {
                    outputHangHoa(hangHoas);
                }
            } else if (chon == 4) {
                locHangBanChay(hangHoas);
            } else if (chon == 0) {
                System.out.println("Thoat chuong trinh");
                break;
            } else {
                System.out.println("Lua chon khong hop le!");
                continue;
            }
        }
    }
}
