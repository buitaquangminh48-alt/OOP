package De_2_v2.Cau_1;

public class Programmer extends NhanVienVP {

    @Override
    public double tinhLuong() {
        return getLuongCoBan() * getHeSoLuong() + overtime;
    }

    public Programmer(String maNV, String name, String ngaySinh, String diaChi, double heSoLuong, int ngayBatDauLam,
            double overtime) {
        super(maNV, name, ngaySinh, diaChi, heSoLuong, ngayBatDauLam);
        this.overtime = overtime;
    }

    private double overtime;

    public double getOvertime() {
        return overtime;
    }

    public void setOvertime(double overtime) {
        this.overtime = overtime;
    }
}
