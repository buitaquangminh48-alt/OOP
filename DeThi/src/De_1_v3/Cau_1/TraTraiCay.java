package De_1_v3.Cau_1;

public class TraTraiCay extends Tra {
    @Override
    public double GiaBan() {
        double fee = getGia();
        if (getSize().equalsIgnoreCase("M")) {
            fee = getGia();
        } else if (getSize().equalsIgnoreCase("L")) {
            fee += 10000;
        } else if (getSize().equalsIgnoreCase("XL")) {
            fee += 20000;
        }

        return fee;
    }

    public TraTraiCay(String maso, String ten, int gia, String size) {
        super(maso, ten, gia);
        Size = size;
    }

    private String Size;

    public String getSize() {
        return Size;
    }

    public void setSize(String size) {
        Size = size;
    }

    @Override
    public void XemThongTin() {
        System.out.println("Mã số: " + getMaso() + ", Tên: " + getTen() + ", Giá: " + GiaBan());
    }
}
