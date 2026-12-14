package DE_THAM_KHAO_2.Cau_2;

import java.util.ArrayList;
import java.util.Scanner;
import java.io.*;
import java.text.DecimalFormat;

public class QLNhanSuBenhVien {

    public static BacSi inputBacSi(Scanner sc) {
        System.out.print("Nhập mã nhân sự: ");
        int maNS = Integer.parseInt(sc.nextLine());

        System.out.print("Nhập họ tên: ");
        String hoTen = sc.nextLine();

        System.out.print("Nhập năm sinh: ");
        int namSinh = Integer.parseInt(sc.nextLine());

        System.out.print("Nhập chuyên khoa: ");
        String chuyenKhoa = sc.nextLine();

        System.out.print("Nhập số ca phẫu thuật: ");
        int soCaPhauThuat = Integer.parseInt(sc.nextLine());

        return new BacSi(maNS, hoTen, namSinh, chuyenKhoa, soCaPhauThuat);
    }

    public static YTa inputYTa(Scanner sc) {
        System.out.print("Nhập mã nhân sự: ");
        int maNS = Integer.parseInt(sc.nextLine());

        System.out.print("Nhập họ tên: ");
        String hoTen = sc.nextLine();

        System.out.print("Nhập năm sinh: ");
        int namSinh = Integer.parseInt(sc.nextLine());

        System.out.print("Nhập số ca trực: ");
        int soCaTruc = Integer.parseInt(sc.nextLine());

        return new YTa(maNS, hoTen, namSinh, soCaTruc);
    }

    public static KyThuatVien inputKyThuatVien(Scanner sc) {
        System.out.print("Nhập mã nhân sự: ");
        int maNS = Integer.parseInt(sc.nextLine());

        System.out.print("Nhập họ tên: ");
        String hoTen = sc.nextLine();

        System.out.print("Nhập năm sinh: ");
        int namSinh = Integer.parseInt(sc.nextLine());

        System.out.print("Nhập số xét nghiệm: ");
        int soXetNghiem = Integer.parseInt(sc.nextLine());

        return new KyThuatVien(maNS, hoTen, namSinh, soXetNghiem);
    }

    public static void docFile(
            String fileName,
            ArrayList<NhanSu> nhanSus) {

        System.out.println("Đường dẫn file: "
                + new File(fileName).getAbsolutePath());

        File file = new File(fileName);

        // Chưa có file thì không có dữ liệu để đọc
        if (!file.exists()) {
            System.out.println("Chưa có file dữ liệu, bắt đầu danh sách rỗng!");
            return;
        }

        // Tránh đọc trùng nếu danh sách đã có dữ liệu
        nhanSus.clear();

        try (BufferedReader br = new BufferedReader(
                new FileReader(fileName))) {

            String line;
            int lineNumber = 0;

            while ((line = br.readLine()) != null) {
                lineNumber++;

                if (line.isBlank()) {
                    continue;
                }

                String[] parts = line.split(",", -1);

                try {
                    int loai = Integer.parseInt(parts[0]);

                    if (loai == 1 && parts.length == 6) {
                        int maNS = Integer.parseInt(parts[1]);
                        String hoTen = parts[2];
                        int namSinh = Integer.parseInt(parts[3]);
                        String chuyenKhoa = parts[4];
                        int soCaPhauThuat = Integer.parseInt(parts[5]);

                        nhanSus.add(new BacSi(
                                maNS, hoTen, namSinh,
                                chuyenKhoa, soCaPhauThuat));

                    } else if (loai == 2 && parts.length == 5) {
                        int maNS = Integer.parseInt(parts[1]);
                        String hoTen = parts[2];
                        int namSinh = Integer.parseInt(parts[3]);
                        int soCaTruc = Integer.parseInt(parts[4]);

                        nhanSus.add(new YTa(
                                maNS, hoTen, namSinh, soCaTruc));

                    } else if (loai == 3 && parts.length == 5) {
                        int maNS = Integer.parseInt(parts[1]);
                        String hoTen = parts[2];
                        int namSinh = Integer.parseInt(parts[3]);
                        int soXetNghiem = Integer.parseInt(parts[4]);

                        System.out.println("DEBUG: " + maNS + " | "
                                + hoTen + " | " + namSinh + " | " + soXetNghiem);

                        nhanSus.add(new KyThuatVien(
                                maNS, hoTen, namSinh, soXetNghiem));

                    } else {
                        System.out.println(
                                "Dòng " + lineNumber + " không hợp lệ!");
                    }

                } catch (NumberFormatException e) {
                    System.out.println(
                            "Lỗi dữ liệu số tại dòng " + lineNumber);
                }
            }

            System.out.println(
                    "Đọc file thành công! Đã tải "
                            + nhanSus.size() + " nhân sự.");

        } catch (IOException e) {
            System.out.println("Lỗi đọc file: " + e.getMessage());
        }
    }

    public static void ghiFile(
            String fileName,
            ArrayList<NhanSu> nhanSus) {

        System.out.println("Đường dẫn file: "
                + new File(fileName).getAbsolutePath());

        try (BufferedWriter bw = new BufferedWriter(
                new FileWriter(fileName))) {

            for (NhanSu ns : nhanSus) {

                if (ns instanceof BacSi bs) {
                    bw.write("1," + bs.getMaNS() + ","
                            + bs.getHoTen() + ","
                            + bs.getNamSinh() + ","
                            + bs.getChuyenKhoa() + ","
                            + bs.getSoCaPhauThuat());
                }

                else if (ns instanceof YTa yt) {
                    bw.write("2," + yt.getMaNS() + ","
                            + yt.getHoTen() + ","
                            + yt.getNamSinh() + ","
                            + yt.getSoCaTruc());
                }

                else if (ns instanceof KyThuatVien ktv) {
                    bw.write("3," + ktv.getMaNS() + ","
                            + ktv.getHoTen() + ","
                            + ktv.getNamSinh() + ","
                            + ktv.getSoXetNghiem());
                }

                bw.newLine();
            }

            System.out.println("Ghi file thành công!");

        } catch (IOException e) {
            System.out.println("Lỗi ghi file: " + e.getMessage());
        }
    }

    public static void outputBangLuongNhanSu(ArrayList<NhanSu> nhanSus) {
        DecimalFormat df = new DecimalFormat();
        double tongLuongCanTra = 0;
        for (NhanSu nhanSu : nhanSus) {
            tongLuongCanTra += nhanSu.tinhLuong();
            System.out.println(nhanSu);
        }
        System.out.println("Tổng lương cần phải trả: " + df.format(tongLuongCanTra));
    }

    public static void searchLuong(ArrayList<NhanSu> nhanSus, String keyword) {
        boolean found = false;
        for (NhanSu nhanSu : nhanSus) {
            if (nhanSu.getHoTen().toLowerCase().contains(keyword.toLowerCase())) {
                System.out.println(nhanSu);
                found = true;
            }
        }

        if (!found) {
            System.out.println("Không tìm thấy nhân sự!");
        }
    }

    public static void sortLuong(ArrayList<NhanSu> nhanSus) {
        ArrayList<BacSi> bacSis = new ArrayList<>();

        for (NhanSu nhanSu : nhanSus) {
            if (nhanSu instanceof BacSi) {
                bacSis.add((BacSi) nhanSu);
            }
        }

        bacSis.sort((b1, b2) -> Double.compare(b2.tinhLuong(), b1.tinhLuong()));

        for (BacSi bacSi : bacSis) {
            System.out.println(bacSi);
        }
    }

    public static void main(String[] args) throws NumberFormatException {
        Scanner sc = new Scanner(System.in);

        ArrayList<NhanSu> nhanSus = new ArrayList<>();

        docFile("nhansu.txt", nhanSus);

        while (true) {
            System.out.println("\n========== MENU ==========");
            System.out.println("1. Thêm bác sĩ");
            System.out.println("2. Thêm ý tá");
            System.out.println("3. Thêm kỹ thuật viên");
            System.out.println("4. In ra thông tin lương của tất cả nhân sự");
            System.out.println("5. Tìm thông tin lương của tất cả nhân sự");
            System.out.println("6. Sắp xếp lương giảm dần của bác sĩ");
            System.out.println("0. Thoát");

            System.out.print("Chọn: ");
            int chon = Integer.parseInt(sc.nextLine());

            if (chon == 1) {
                try {
                    nhanSus.add(inputBacSi(sc));
                    ghiFile("nhansu.txt", nhanSus);
                    System.out.println("Thêm bác sĩ thành công!");
                } catch (NumberFormatException e) {
                    System.out.println("Dữ liệu không hợp lệ: " + e.getMessage());
                }
            } else if (chon == 2) {
                try {
                    nhanSus.add(inputYTa(sc));
                    ghiFile("nhansu.txt", nhanSus);
                    System.out.println("Thêm y tá thành công!");
                } catch (NumberFormatException e) {
                    System.out.println("Dữ liệu không hợp lệ: " + e.getMessage());
                }
            } else if (chon == 3) {
                try {
                    nhanSus.add(inputKyThuatVien(sc));
                    ghiFile("nhansu.txt", nhanSus);
                    System.out.println("Thêm kỹ thuật viên thành công!");
                } catch (NumberFormatException e) {
                    System.out.println("Dữ liệu không hợp lệ: " + e.getMessage());
                }
            } else if (chon == 4) {
                outputBangLuongNhanSu(nhanSus);
            } else if (chon == 5) {
                System.out.print("Nhập keyword: ");
                String keyword = sc.nextLine();
                searchLuong(nhanSus, keyword);
            } else if (chon == 6) {
                sortLuong(nhanSus);
            } else if (chon == 0) {
                System.out.println("Thoát chương trình");
                return;
            } else {
                System.out.println("Lựa chọn không hợp lệ, nhập lại!");
            }
        }
    }
}
