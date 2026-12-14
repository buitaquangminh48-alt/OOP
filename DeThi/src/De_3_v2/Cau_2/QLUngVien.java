package De_3_v2.Cau_2;

import java.util.ArrayList;
import java.util.Scanner;

public class QLUngVien {
    private static ArrayList<ThiSinh> dsThiSinh = new ArrayList<>();

    public static void inputNhanVienHopDong(Scanner sc) {
        System.out.print("Nhập tên nhân viên: ");
        String name = sc.nextLine();

        System.out.print("Nhập số CMND: ");
        int soCMND = Integer.parseInt(sc.nextLine());

        System.out.print("Nhập địa chỉ: ");
        String diaChi = sc.nextLine();

        System.out.print("Nhập điểm môn tin học văn phòng: ");
        double diemTinHocVanPhong = Double.parseDouble(sc.nextLine());

        dsThiSinh.add(new NhanVienHopDong(name, soCMND, diaChi, diemTinHocVanPhong));
    }

    public static void inputVienChuc(Scanner sc) {
        System.out.print("Nhập tên viên chức: ");
        String name = sc.nextLine();

        System.out.print("Nhập số CMND: ");
        int soCMND = Integer.parseInt(sc.nextLine());

        System.out.print("Nhập địa chỉ: ");
        String diaChi = sc.nextLine();

        System.out.print("Nhập điểm môn tin học văn phòng: ");
        double diemTinHocVanPhong = Double.parseDouble(sc.nextLine());

        System.out.print("Nhập điểm môn quản lý nhà nước: ");
        double diemQuanLyNhaNuoc = Double.parseDouble(sc.nextLine());

        dsThiSinh.add(new VienChuc(name, soCMND, diaChi, diemTinHocVanPhong, diemQuanLyNhaNuoc));
    }

    public static void inputLanhDao(Scanner sc) {
        System.out.print("Nhập tên lãnh đạo: ");
        String name = sc.nextLine();

        System.out.print("Nhập số CMND: ");
        int soCMND = Integer.parseInt(sc.nextLine());

        System.out.print("Nhập địa chỉ: ");
        String diaChi = sc.nextLine();

        System.out.print("Nhập điểm môn tin học văn phòng: ");
        double diemTinHocVanPhong = Double.parseDouble(sc.nextLine());

        System.out.print("Nhập điểm môn lý luận chính trị: ");
        double diemLyLuanChinhTri = Double.parseDouble(sc.nextLine());

        dsThiSinh.add(new LanhDao(name, soCMND, diaChi, diemTinHocVanPhong, diemLyLuanChinhTri));
    }

    public static void outputNhanVienTrungTuyen() {
        System.out.printf("%-22s %-12s %-20s %-10s %-20s%n",
                "Họ tên", "Số CMND", "Địa chỉ", "Điểm TB", "Vị trí");
        for (ThiSinh ts : dsThiSinh) {
            ts.xemThongTin();
        }
    }

    public static void main(String[] args) throws IllegalArgumentException {
        Scanner sc = new Scanner(System.in);

        do {
            System.out.println("\n========== MENU ==========");
            System.out.println("1. Nhập thí sinh ứng tuyển vị trí nhân viên.");
            System.out.println("2. Nhập thí sinh ứng tuyển vị trí viên chức.");
            System.out.println("3. Nhập thí sinh ứng tuyển vị trí lãnh đạo.");
            System.out.println("4. Xuất thí sinh trúng tuyển.");
            System.out.println("0. Thoát chương trình.");
            System.out.print("Chọn: ");

            try {
                int chon = Integer.parseInt(sc.nextLine());

                if (chon == 1) {
                    inputNhanVienHopDong(sc);
                    System.out.println("Thêm nhân viên thành công!");
                } else if (chon == 2) {
                    inputVienChuc(sc);
                    System.out.println("Thêm viên chức thành công!");
                } else if (chon == 3) {
                    inputLanhDao(sc);
                    System.out.println("Thêm lãnh đạo thành công!");
                } else if (chon == 4) {
                    outputNhanVienTrungTuyen();
                } else if (chon == 0) {
                    sc.close();
                    break;
                } else {
                    System.out.println("Lựa chọn không hợp lệ!");
                }
            } catch (IllegalArgumentException e) {
                System.out.println("Dữ liệu không hợp lệ: " + e.getMessage());
            }
        } while (true);

    }
}
