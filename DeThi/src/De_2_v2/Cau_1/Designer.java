package De_2_v2.Cau_1;

public class Designer extends NhanVienVP {

    @Override
    public double tinhLuong() {
        // TODO Auto-generated method stub
        return getLuongCoBan() * getHeSoLuong() + bonus;
    }

    public Designer(String maNV, String name, String ngaySinh, String diaChi, double heSoLuong, int ngayBatDauLam,
            double bonus) {
        super(maNV, name, ngaySinh, diaChi, heSoLuong, ngayBatDauLam);
        this.bonus = bonus;
    }

    private double bonus;

    public double getBonus() {
        return bonus;
    }

    public void setBonus(double bonus) {
        this.bonus = bonus;
    }
}
