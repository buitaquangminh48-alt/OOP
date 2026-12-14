package De_3_v1.Cau_2;

import java.text.DecimalFormat;

public class Oto extends PhuongTien {

    @Override
    public String toString() {
        DecimalFormat df = new DecimalFormat();

        return "Mã xe: " + getMaXe()
                + " | Hãng sản xuất: " + getHangSanXuat()
                + " | Năm sản xuất: " + getNamSanXuat()
                + " | Giá thuê ngày: " + getGiaThueNgay()
                + " | Số ngày thuê: " + getSoNgayThue()
                + " | Tính tiền thuê: " + df.format(tinhTienThue())
                + " | Đánh giá yêu cầu: " + danhGiaYeuCau()
                + " | Số ghế ngồi: " + soGheNgoi
                + " | Loại động cơ: " + loaiDongCo;
    }

    public Oto(String maXe, String hangSanXuat, int namSanXuat, double giaThueNgay, int soNgayThue, int soGheNgoi,
            String loaiDongCo) throws Exception {
        super(maXe, hangSanXuat, namSanXuat, giaThueNgay, soNgayThue);
        this.soGheNgoi = soGheNgoi;
        this.loaiDongCo = loaiDongCo;
    }

    @Override
    public String danhGiaYeuCau() {
        if (getSoNgayThue() >= 7) {
            return "Áp dụng chiết khấu 10% tổng hóa đơn";
        } else {
            return "Đã áp dụng đơn giá chuẩn";
        }
    }

    @Override
    public double tinhTienThue() {
        double fee = 0;
        if (soGheNgoi > 7) {
            fee += (getGiaThueNgay() * getSoNgayThue()) + (200000 * getSoNgayThue());
        } else {
            fee += getGiaThueNgay() * getSoNgayThue();
        }
        return fee;

    }

    private int soGheNgoi;
    private String loaiDongCo;

    public int getSoGheNgoi() {
        return soGheNgoi;
    }

    public void setSoGheNgoi(int soGheNgoi) {
        this.soGheNgoi = soGheNgoi;
    }

    public String getLoaiDongCo() {
        return loaiDongCo;
    }

    public void setLoaiDongCo(String loaiDongCo) {
        this.loaiDongCo = loaiDongCo;
    }

}
