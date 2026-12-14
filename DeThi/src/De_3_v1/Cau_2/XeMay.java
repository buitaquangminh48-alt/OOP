package De_3_v1.Cau_2;

import java.text.DecimalFormat;

public class XeMay extends PhuongTien {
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
                + " | Dung tích: " + dungTich + " cc";
    }

    @Override
    public String danhGiaYeuCau() {
        if (dungTich > 175) {
            return "Yêu cầu Giấy phép lái xe hạng A2";
        } else {
            return "Yêu cầu giấy phép lái xe hạng A1";
        }
    }

    @Override
    public double tinhTienThue() {
        double fee = 0;
        if (dungTich > 175) {
            fee += (getGiaThueNgay() * getSoNgayThue()) + (100000 * getSoNgayThue());
        } else {
            fee += getGiaThueNgay() * getSoNgayThue();
        }
        return fee;
    }

    public XeMay(String maXe, String hangSanXuat, int namSanXuat, double giaThueNgay, int soNgayThue, int dungTich)
            throws Exception {
        super(maXe, hangSanXuat, namSanXuat, giaThueNgay, soNgayThue);
        this.dungTich = dungTich;
    }

    private int dungTich;

    public int getDungTich() {
        return dungTich;
    }

    public void setDungTich(int dungTich) {
        this.dungTich = dungTich;
    }
}
