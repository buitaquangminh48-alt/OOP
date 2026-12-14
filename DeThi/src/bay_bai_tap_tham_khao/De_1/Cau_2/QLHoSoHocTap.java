package bay_bai_tap_tham_khao.De_1.Cau_2;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.Scanner;

public class QLHoSoHocTap {
    private static ArrayList<HoSoHocTap> hoSoHocTaps = new ArrayList<>();

    public static void inputHoSoHocTap(Scanner sc) {
        System.out.println("chon loai khoa hoc (1 - VIDEO, 2 - LOPAO): ");
        int loai = Integer.parseInt(sc.nextLine());

        System.out.println("nhap ma hoc vien: ");
        String maHocVien = sc.nextLine();

        System.out.println("nhap ten hoc vien: ");
        String tenHocVien = sc.nextLine();

        System.out.println("nhap khoa: ");
        String khoa = sc.nextLine();

        System.out.println("nhap ngay hoc: ");
        String ngayHoc = sc.nextLine();

        if (loai == 1) {
            System.out.println("nhap ma thiet bi: ");
            String maThietBi = sc.nextLine();

            System.out.println("nhap so gio video: ");
            double soGioVideo = Double.parseDouble(sc.nextLine());

            System.out.println("nhap so gio luyen tap: ");
            double soGioLuyenTap = Double.parseDouble(sc.nextLine());
            hoSoHocTaps
                    .add(new HocQuaVideo(maHocVien, tenHocVien, khoa, ngayHoc, maThietBi, soGioVideo, soGioLuyenTap));
        } else if (loai == 2) {
            System.out.println("nhap ghi chu: ");
            String ghiChu = sc.nextLine();

            System.out.println("nhap so buoi hoc");
            int soBuoiHoc = Integer.parseInt(sc.nextLine());
            while (soBuoiHoc < 3 || soBuoiHoc > 6) {
                System.out.println("So buoi hoc phai tu 3 den 6, nhap lai: ");
                soBuoiHoc = Integer.parseInt(sc.nextLine());
            }
            ArrayList<BuoiHoc> dsBuoiHocs = new ArrayList<>();
            for (int i = 0; i < soBuoiHoc; i++) {
                System.out.println("nhap thoi diem: ");
                String thoiDiem = sc.nextLine();

                System.out.println("nhap ten lop ao: ");
                String tenLop = sc.nextLine();

                System.out.println("nhap so gio: ");
                double soGio = Double.parseDouble(sc.nextLine());
                dsBuoiHocs.add(new BuoiHoc(thoiDiem, tenLop, soGio));
            }
            hoSoHocTaps.add(new HocQuaLopAo(maHocVien, tenHocVien, khoa, ngayHoc, ghiChu, dsBuoiHocs));
        } else {
            System.out.println("loai lop hoc ko hop le!");
        }
    }

    public static void outputHoSoHocTap() {
        for (HoSoHocTap h : hoSoHocTaps) {
            System.out.println(h);
        }
    }

    public static void searchHoSoHocTap(String keyword) {
        for (HoSoHocTap h : hoSoHocTaps) {
            if (h.getMaHocVien().toLowerCase().contains(keyword.toLowerCase())) {
                System.out.println(h);
            }
        }
    }

    public static void thongKeChuyenCanTheoKhoa() {
        HashMap<String, Double> tongChiSo = new HashMap<>();
        HashMap<String, Integer> soLuong = new HashMap<>();

        for (HoSoHocTap h : hoSoHocTaps) {
            String khoa = h.getKhoa();

            tongChiSo.put(khoa, tongChiSo.getOrDefault(khoa, 0.0) + h.chiSoChuyenCan());
            soLuong.put(khoa, soLuong.getOrDefault(khoa, 0) + 1);
        }

        for (String khoa : tongChiSo.keySet()) {
            double trungbinh = tongChiSo.get(khoa) / soLuong.get(khoa);
            System.out.println("khoa: " + khoa + " | trung binh chuyen can: " + trungbinh);
        }
    }

    public static void top5ChuyenCanCaoNhatTrongNgay(String nhapNgay) {
        ArrayList<HoSoHocTap> dsTheoNgay = new ArrayList<>();

        for (HoSoHocTap h : hoSoHocTaps) {
            if (h.getNgayHoc().equals(nhapNgay)) {
                dsTheoNgay.add(h);
            }
        }

        dsTheoNgay.sort((h1, h2) -> Double.compare(h2.chiSoChuyenCan(), h1.chiSoChuyenCan()));

        int dem = Math.min(5, dsTheoNgay.size());

        for (int i = 0; i < dem; i++) {
            System.out.println(dsTheoNgay.get(i));
        }
    }

    public static void main(String[] args) throws IllegalArgumentException {
        Scanner sc = new Scanner(System.in);
        while (true) {
            System.out.println("\n========== menu ==========");
            System.out.println("1. them moi thong tin ho so hoc tap");
            System.out.println("2. in danh sach ho so hoc tap");
            System.out.println("3. in danh sach ho so hoc tap theo ma hoc vien nhap tu ban phim");
            System.out.println("4. tinh va in chi so chuyen can trung binh cua tung khoa quan ly (gom nhom theo khoa)");
            System.out.println(
                    "5. in danh sach 5 ho so hoc tap co chi so chuyen can cao nhat trong ngay nhap tu ban phim, sap xep giam dan theo chi so chuyen can");
            System.out.println("0. thoat");
            System.out.println("chon: ");

            try {
                int chon = Integer.parseInt(sc.nextLine());
                if (chon == 1) {
                    try {
                        inputHoSoHocTap(sc);
                    } catch (IllegalArgumentException e) {
                        System.out.println("du lieu ko hop le: " + e.getMessage());
                    }
                } else if (chon == 2) {
                    outputHoSoHocTap();
                } else if (chon == 3) {
                    System.out.println("nhap ma hoc vien can tim: ");
                    searchHoSoHocTap(sc.nextLine());
                } else if (chon == 4) {
                    thongKeChuyenCanTheoKhoa();
                } else if (chon == 5) {
                    System.out.println("nhap ngay hoc: ");
                    top5ChuyenCanCaoNhatTrongNgay(sc.nextLine());
                } else if (chon == 0) {
                    sc.close();
                    break;
                } else {
                    System.out.println("lua chon khong hop le!");
                }
            } catch (IllegalArgumentException e) {
                System.out.println("du lieu ko hop le: " + e.getMessage());
            }
        }

    }
}
