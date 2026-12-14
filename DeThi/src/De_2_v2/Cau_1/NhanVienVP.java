package De_2_v2.Cau_1;

public abstract class NhanVienVP {
    public NhanVienVP(String maNV, String name, String ngaySinh, String diaChi, double heSoLuong, int ngayBatDauLam) {
        this.maNV = maNV;
        this.name = name;
        this.ngaySinh = ngaySinh;
        this.diaChi = diaChi;
        this.heSoLuong = heSoLuong;
        this.ngayBatDauLam = ngayBatDauLam;
    }

    @Override
    public String toString() {
        return "NhanVien [maNV=" + maNV + ", name=" + name + ", ngaySinh=" + ngaySinh + ", diaChi=" + diaChi
                + ", heSoLuong=" + heSoLuong + ", ngayBatDauLam=" + ngayBatDauLam + ", tinhLuong=" + tinhLuong() + "]";
    }

    private String maNV;
    private String name;
    private String ngaySinh;
    private String diaChi;
    private double heSoLuong;
    private int ngayBatDauLam;
    private static final double luongCoBan = 35_000_000;

    public double getLuongCoBan() {
        return luongCoBan;
    }

    public String getMaNV() {
        return maNV;
    }

    public void setMaNV(String maNV) {
        this.maNV = maNV;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getNgaySinh() {
        return ngaySinh;
    }

    public void setNgaySinh(String ngaySinh) {
        this.ngaySinh = ngaySinh;
    }

    public String getDiaChi() {
        return diaChi;
    }

    public void setDiaChi(String diaChi) {
        this.diaChi = diaChi;
    }

    public double getHeSoLuong() {
        return heSoLuong;
    }

    public void setHeSoLuong(double heSoLuong) {
        this.heSoLuong = heSoLuong;
    }

    public int getNgayBatDauLam() {
        return ngayBatDauLam;
    }

    public void setNgayBatDauLam(int ngayBatDauLam) {
        this.ngayBatDauLam = ngayBatDauLam;
    }

    public abstract double tinhLuong();
}
