package De_1_v3.Cau_1;

public class Thach {
    public Thach(String tenLoaiThach, int giaLoaiThach) {
        this.tenLoaiThach = tenLoaiThach;
        this.giaLoaiThach = giaLoaiThach;
    }

    private String tenLoaiThach;
    private int giaLoaiThach;

    public String getTenLoaiThach() {
        return tenLoaiThach;
    }

    public void setTenLoaiThach(String tenLoaiThach) {
        this.tenLoaiThach = tenLoaiThach;
    }

    public int getGiaLoaiThach() {
        return giaLoaiThach;
    }

    public void setGiaLoaiThach(int giaLoaiThach) {
        this.giaLoaiThach = giaLoaiThach;
    }
}
