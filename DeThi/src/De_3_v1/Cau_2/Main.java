package De_3_v1.Cau_2;

import java.util.ArrayList;
import java.util.Scanner;

public class Main {
    public static Oto inputOto(Scanner sc) throws Exception {
        System.out.print("Nhập mã xe: ");
        String maXe = sc.nextLine();

        System.out.print("Nhập hãng sản xuất: ");
        String hangSanXuat = sc.nextLine();

        System.out.print("Nhập năm sản xuất: ");
        int namSanXuat = Integer.parseInt(sc.nextLine());

        System.out.print("Nhập giá thuê ngày: ");
        double giaThueNgay = Double.parseDouble(sc.nextLine());

        System.out.print("Nhập số ngày thuê: ");
        int soNgayThue = Integer.parseInt(sc.nextLine());

        System.out.print("Nhập số ghế ngồi: ");
        int soGheNgoi = Integer.parseInt(sc.nextLine());

        System.out.print("Nhập loại đong loại động cơ (Xăng/Điện): ");
        String loaiDongCo = sc.nextLine().trim();

        return new Oto(maXe, hangSanXuat, namSanXuat, giaThueNgay, soNgayThue, soGheNgoi, loaiDongCo);
    }

    public static XeMay inputXeMay(Scanner sc) throws Exception {
        System.out.print("Nhập mã xe: ");
        String maXe = sc.nextLine();

        System.out.print("Nhập hãng sản xuất: ");
        String hangSanXuat = sc.nextLine();

        System.out.print("Nhập năm sản xuất: ");
        int namSanXuat = Integer.parseInt(sc.nextLine());

        System.out.print("Nhập giá thuê ngày: ");
        double giaThueNgay = Double.parseDouble(sc.nextLine());

        System.out.print("Nhập số ngày thuê: ");
        int soNgayThue = Integer.parseInt(sc.nextLine());

        System.out.print("Nhập dung tích(>175cc hoặc <=175cc): ");
        int dungTich = Integer.parseInt(sc.nextLine());

        return new XeMay(maXe, hangSanXuat, namSanXuat, giaThueNgay, soNgayThue, dungTich);
    }

    public static void outputPhuongTien(ArrayList<PhuongTien> phuongTiens) {
        for (PhuongTien phuongTien : phuongTiens) {
            System.out.println(phuongTien);
        }
    }

    public static void locDanhSachHopDong(ArrayList<PhuongTien> phuongTiens) {
        for (PhuongTien phuongTien : phuongTiens) {
            if (phuongTien.tinhTienThue() > 5000000) {
                System.out.println(phuongTien);
            } else {
                System.out.println("Không có hợp đồng nào có tổng tiền thuê trên 5.000.000 VNĐ!");
            }
        }
    }

    public static void main(String[] args) throws Exception {
        Scanner sc = new Scanner(System.in);
        ArrayList<PhuongTien> phuongTiens = new ArrayList<>();

        while (true) {
            System.out.println("\n========== MENU ==========");
            System.out.println("1. Nhập ô tô");
            System.out.println("2. Nhập xe máy");
            System.out.println("3. Hiển thị danh sách xe");
            System.out.println(
                    "4. Thống kê và lọc danh sách các hợp đồng cho thuê có tổng tiền thanh toán trên 5.000.000 VNĐ");
            System.out.println("0. Thoát");
            System.out.print("Chọn: ");
            int chon = Integer.parseInt(sc.nextLine());

            if (chon == 1) {
                try {
                    phuongTiens.add(inputOto(sc));
                    System.out.println("Thêm ô tô thành công!");
                } catch (IllegalArgumentException e) {
                    System.out.println("Dữ liệu không hợp lệ: " + e.getMessage());
                }
            } else if (chon == 2) {
                try {
                    phuongTiens.add(inputXeMay(sc));
                    System.out.println("Thêm xe máy thành công!");
                } catch (IllegalArgumentException e) {
                    System.out.println("Dữ liệu không hợp lệ: " + e.getMessage());
                }
            } else if (chon == 3) {
                outputPhuongTien(phuongTiens);
            } else if (chon == 4) {
                locDanhSachHopDong(phuongTiens);
            } else if (chon == 0) {
                System.out.println("Thoát chương trình");
                return;
            } else {
                System.out.println("Lựa chọn không hợp lệ nhập lại!");
            }
        }
    }
}
