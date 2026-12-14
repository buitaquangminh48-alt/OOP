package De_1_v3.Cau_1;

public abstract class Tra {
    public Tra(String maso, String ten, int gia) {
        Maso = maso;
        Ten = ten;
        Gia = gia;
    }

    private String Maso;
    private String Ten;
    private int Gia;

    public String getMaso() {
        return Maso;
    }

    public void setMaso(String maso) {
        Maso = maso;
    }

    public String getTen() {
        return Ten;
    }

    public void setTen(String ten) {
        Ten = ten;
    }

    public int getGia() {
        return Gia;
    }

    public void setGia(int gia) {
        Gia = gia;
    }

    public abstract double GiaBan();

    public abstract void XemThongTin();
}
