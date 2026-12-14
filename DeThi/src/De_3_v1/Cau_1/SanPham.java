package De_3_v1.Cau_1;

public class SanPham {
    @Override
    public String toString() {
        return "Mã sản phẩm: " + maSP + " | Tên sản phẩm: " + tenSP + " | Đơn giá: " + donGia
                + " | Số lượng mua: " + soLuongMua
                + " | Tính thành tiền: " + tinhThanhTien() + " | Tính giảm giá: " + tinhGiamGia()
                + " | Tính thực thanh toán: "
                + tinhThucThanhToan();
    }

    public SanPham() {
        this.maSP = "";
        this.tenSP = "";
        this.donGia = 1.0;
        this.soLuongMua = 0;
    }

    public SanPham(String maSP, String tenSP, double donGia, int soLuongMua) throws Exception {
        this.maSP = maSP;
        this.tenSP = tenSP;
        if (donGia <= 0) {
            throw new Exception("Don gia phai lon hon 0!");
        } else {
            this.donGia = donGia;
        }

        if (soLuongMua < 0) {
            throw new Exception("So luong mua phai lon hon 0!");
        } else {
            this.soLuongMua = soLuongMua;
        }
    }

    private String maSP;
    private String tenSP;
    private double donGia;
    private int soLuongMua;

    public String getMaSP() {
        return maSP;
    }

    public void setMaSP(String maSP) {
        this.maSP = maSP;
    }

    public String getTenSP() {
        return tenSP;
    }

    public void setTenSP(String tenSP) {
        this.tenSP = tenSP;
    }

    public double getDonGia() {
        return donGia;
    }

    public void setDonGia(double donGia) {
        if (donGia > 0) {
            this.donGia = donGia;
        } else {
            System.out.println("Đơn giá phải lớn hơn 0!");
        }
    }

    public int getSoLuongMua() {
        return soLuongMua;
    }

    public void setSoLuongMua(int soLuongMua) {
        if (soLuongMua >= 0) {
            this.soLuongMua = soLuongMua;
        } else {
            System.out.println("Số lượng phải >= 0!");
        }
    }

    public double tinhThanhTien() {
        return this.getDonGia() * this.getSoLuongMua();
    }

    public double tinhGiamGia() {
        if (soLuongMua >= 10) {
            return tinhThanhTien() * 0.1;
        }
        return 0;
    }

    public double tinhThucThanhToan() {
        return tinhThanhTien() - tinhGiamGia();
    }

}
