package De_3_v1.Cau_2;

public abstract class PhuongTien {
    public PhuongTien(String maXe, String hangSanXuat, int namSanXuat, double giaThueNgay, int soNgayThue)
            throws Exception {
        this.maXe = maXe;
        this.hangSanXuat = hangSanXuat;
        this.namSanXuat = namSanXuat;
        if (giaThueNgay > 0) {
            this.giaThueNgay = giaThueNgay;
        } else {
            throw new IllegalArgumentException("Giá thuê phải lớn hơn 0!");
        }

        if (soNgayThue > 0) {
            this.soNgayThue = soNgayThue;
        } else {
            throw new IllegalArgumentException("Số ngày thuê phải lớn hơn 0!");
        }
    }

    private String maXe;
    private String hangSanXuat;
    private int namSanXuat;
    private double giaThueNgay;
    private int soNgayThue;

    public String getMaXe() {
        return maXe;
    }

    public void setMaXe(String maXe) {
        this.maXe = maXe;
    }

    public String getHangSanXuat() {
        return hangSanXuat;
    }

    public void setHangSanXuat(String hangSanXuat) {
        this.hangSanXuat = hangSanXuat;
    }

    public int getNamSanXuat() {
        return namSanXuat;
    }

    public void setNamSanXuat(int namSanXuat) {
        this.namSanXuat = namSanXuat;
    }

    public double getGiaThueNgay() {
        return giaThueNgay;
    }

    public void setGiaThueNgay(double giaThueNgay) {
        if (giaThueNgay > 0) {
            this.giaThueNgay = giaThueNgay;
        } else {
            System.out.println("Giá thuê phải lớn hơn 0!");
        }
    }

    public int getSoNgayThue() {
        return soNgayThue;
    }

    public void setSoNgayThue(int soNgayThue) {
        if (soNgayThue > 0) {
            this.soNgayThue = soNgayThue;
        } else {
            System.out.println("Số ngày thuê phải lớn hơn 0!");
        }
    }

    public abstract double tinhTienThue();

    public abstract String danhGiaYeuCau();

}
