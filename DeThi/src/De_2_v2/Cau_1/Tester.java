package De_2_v2.Cau_1;

public class Tester extends NhanVienVP {

    @Override
    public double tinhLuong() {
        // TODO Auto-generated method stub
        return getLuongCoBan() * getHeSoLuong() + error * 200000;
    }

    public Tester(String maNV, String name, String ngaySinh, String diaChi, double heSoLuong, int ngayBatDauLam,
            double error) {
        super(maNV, name, ngaySinh, diaChi, heSoLuong, ngayBatDauLam);
        this.error = error;
    }

    private double error;

    public double getError() {
        return error;
    }

    public void setError(double error) {
        this.error = error;
    }
}
