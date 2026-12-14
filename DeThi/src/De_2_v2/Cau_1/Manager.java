package De_2_v2.Cau_1;

public class Manager extends NhanVienVP {

    public Manager(String maNV, String name, String ngaySinh, String diaChi, double heSoLuong, int ngayBatDauLam) {
        super(maNV, name, ngaySinh, diaChi, heSoLuong, ngayBatDauLam);
    }

    @Override
    public double tinhLuong() {
        // TODO Auto-generated method stub
        return getLuongCoBan() * getHeSoLuong();
    }

}
