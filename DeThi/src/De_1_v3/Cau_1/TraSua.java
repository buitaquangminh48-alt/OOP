package De_1_v3.Cau_1;

import java.util.ArrayList;

public class TraSua extends Tra {
    @Override
    public double GiaBan() {
        double tongGia = getGia();
        if (dsThach != null) {
            for (Thach thach : dsThach) {
                tongGia += thach.getGiaLoaiThach();
            }
        }
        return tongGia;
    }

    public TraSua(String maso, String ten, int gia, ArrayList<Thach> dsThach) {
        super(maso, ten, gia);
        this.dsThach = dsThach;
    }

    private ArrayList<Thach> dsThach;

    public ArrayList<Thach> dsThach() {
        return dsThach;
    }

    public void setDsThach(ArrayList<Thach> dsThach) {
        this.dsThach = dsThach;
    }

    @Override
    public void XemThongTin() {
        System.out.println("Mã số: " + getMaso() + ", Tên: " + getTen() + ", Giá: " + GiaBan());
    }

}
