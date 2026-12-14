package De_1_v3.Cau_1;

import java.util.ArrayList;
import java.util.Scanner;

public class QuanLyTra {
    private static ArrayList<Tra> dsTra = new ArrayList<>();

    public static void nhapTra(Scanner sc) throws IllegalArgumentException {
        System.out.print("Nhập loại trà (1 - Trà sữa, 2 - Trà trái cây): ");
        int loai = Integer.parseInt(sc.nextLine());

        System.out.print("Nhập mã số: ");
        String Maso = sc.nextLine();

        System.out.print("Nhập tên: ");
        String Ten = sc.nextLine();

        System.out.print("Nhập giá: ");
        int Gia = Integer.parseInt(sc.nextLine());

        if (loai == 1) {
            ArrayList<Thach> dsThach = new ArrayList<>();
            System.out.print("Nhập số lượng loại thạch: ");
            int n = Integer.parseInt(sc.nextLine());
            for (int i = 0; i < n; i++) {
                System.out.println("Nhập loại thạch thứ " + (i + 1));
                System.out.print("Nhập tên loại thạch: ");
                String tenLoaiThach = sc.nextLine();

                System.out.print("Nhập giá loại thạch: ");
                int giaLoaiThach = Integer.parseInt(sc.nextLine());

                dsThach.add(new Thach(tenLoaiThach, giaLoaiThach));

            }
            dsTra.add(new TraSua(Maso, Ten, Gia, dsThach));
        } else if (loai == 2) {
            System.out.print("Nhập size(M, L, XL): ");
            String size = sc.nextLine();
            dsTra.add(new TraTraiCay(Maso, Ten, Gia, size));
        } else {
            throw new IllegalArgumentException("Loại trà không hợp lệ!");
        }
        System.out.println("Thêm trà thành công!");
    }

    public static void outputTraTheoTenNhapVao(String keyword) {
        for (Tra tra : dsTra) {
            if (tra.getTen().toLowerCase().contains(keyword.toLowerCase())) {
                tra.XemThongTin();
            }
        }
    }

    public static void sortTra() {
        dsTra.sort((t1, t2) -> Double.compare(t2.GiaBan(), t1.GiaBan()));
        for (Tra tra : dsTra) {
            tra.XemThongTin();
        }
    }

    public static void main(String[] args) throws IllegalArgumentException {
        Scanner sc = new Scanner(System.in);
        while (true) {
            System.out.println("\n========== MENU ==========");
            System.out.println("1. Thêm mới thông tin trà vào danh sách bán");
            System.out.println("2. In thông tin danh sách trà có tên nhập vào từ bàn phím ");
            System.out.println("3. Sắp xếp và in danh sách sách trà theo thứ tự giá giảm dần");
            System.out.println("0. Thoát chương trình");
            System.out.print("Chọn: ");

            try {
                int chon = Integer.parseInt(sc.nextLine());

                if (chon == 1) {
                    try {
                        nhapTra(sc);
                    } catch (IllegalArgumentException e) {
                        System.out.println("Dữ liệu không hợp lệ: " + e.getMessage());
                    }
                } else if (chon == 2) {
                    System.out.print("Nhập từ khóa: ");
                    String keyword = sc.nextLine();
                    outputTraTheoTenNhapVao(keyword);
                } else if (chon == 3) {
                    sortTra();
                } else if (chon == 0) {
                    System.out.println("Thoát chương trình");
                    return;
                } else {
                    System.out.println("Lựa chọn không hợp lệ, chon lại!");
                }
            } catch (IllegalArgumentException e) {
                System.out.println("Dữ liệu không hợp lệ: " + e.getMessage());
            }
        }
    }
}
