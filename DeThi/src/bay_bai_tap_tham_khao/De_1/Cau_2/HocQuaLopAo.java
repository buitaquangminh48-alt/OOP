package bay_bai_tap_tham_khao.De_1.Cau_2;

import java.util.ArrayList;

public class HocQuaLopAo extends HoSoHocTap {
    @Override
    public String toString() {
        return "HoSoHocTap[maHocVien=" + getMaHocVien()
                + ", tenHocVien=" + getTenHocVien()
                + ", khoa=" + getKhoa()
                + ", ngayHoc=" + getNgayHoc()
                + ", chiSo=" + chiSoChuyenCan()
                + ", loai=LOPAO]";
    }

    @Override
    public double chiSoChuyenCan() {
        double trungBinhCongSoGio = 0;
        for (BuoiHoc bh : dsBuoiHoc) {
            trungBinhCongSoGio += bh.getSoGio();
        }
        trungBinhCongSoGio /= dsBuoiHoc.size();
        return trungBinhCongSoGio;
    }

    public HocQuaLopAo(String maHocVien, String tenHocVien, String khoa, String ngayHoc, String ghiChu,
            ArrayList<BuoiHoc> dsBuoiHoc) {
        super(maHocVien, tenHocVien, khoa, ngayHoc);
        this.ghiChu = ghiChu;
        if (dsBuoiHoc == null || dsBuoiHoc.size() < 3 || dsBuoiHoc.size() > 6) {
            throw new IllegalArgumentException(
                    "Danh sach phai co tu 3 den 6 buoi hoc!");
        }
        this.dsBuoiHoc = new ArrayList<>(dsBuoiHoc);
    }

    private String ghiChu;
    private ArrayList<BuoiHoc> dsBuoiHoc;

    public String getGhiChu() {
        return ghiChu;
    }

    public void setGhiChu(String ghiChu) {
        this.ghiChu = ghiChu;
    }

    public ArrayList<BuoiHoc> getDsBuoiHoc() {
        return new ArrayList<>(dsBuoiHoc);
    }

    public void setDsBuoiHoc(ArrayList<BuoiHoc> dsBuoiHoc) {
        if (dsBuoiHoc == null || dsBuoiHoc.size() < 3 || dsBuoiHoc.size() > 6) {
            throw new IllegalArgumentException("Danh sach phai co tu 3 den 6 buoi hoc!");
        }
        this.dsBuoiHoc = new ArrayList<>(dsBuoiHoc);
    }
}
