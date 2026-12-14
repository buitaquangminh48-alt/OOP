package De_1_v1.Cau_1;

public class PhanSo {

    public PhanSo(int tuSo, int mauSo) throws Exception {
        this.tuSo = tuSo;
        if (mauSo != 0) {
            this.mauSo = mauSo;
        } else {
            throw new Exception("Mau so phai khac 0!");
        }
    }

    private int tuSo;
    private int mauSo;

    public int getTuSo() {
        return tuSo;
    }

    public void setTuSo(int tuSo) {
        this.tuSo = tuSo;
    }

    public int getMauSo() {
        return mauSo;
    }

    public void setMauSo(int mauSo) {
        if (mauSo == 0) {
            throw new IllegalArgumentException("Mau so phai khac 0!");
        }
        this.mauSo = mauSo;
    }

    public void chuyenDau() {
        if (mauSo < 0) {
            tuSo = -tuSo;
            mauSo = -mauSo;
        }
    }

    public int ucln(int a, int b) {
        a = Math.abs(a);
        b = Math.abs(b);

        while (b != 0) {
            int temp = a % b;
            a = b;
            b = temp;
        }

        return a;
    }

    public void rutGon() {
        int gcd = ucln(tuSo, mauSo);
        tuSo /= gcd;
        mauSo /= gcd;
    }

    public PhanSo cong(PhanSo ps2) throws Exception {
        int tuso = this.getTuSo() * ps2.getMauSo() + this.getMauSo() * ps2.getTuSo();
        int mauso = this.mauSo * ps2.getMauSo();

        PhanSo ketQua = new PhanSo(tuso, mauso);
        // ketQua.chuyenDau();
        // ketQua.rutGon();

        return ketQua;
    }

    public double giaTriThuc() {
        return (double) tuSo / mauSo;
    }

    @Override
    public String toString() {
        chuyenDau();
        rutGon();
        return tuSo + "/" + mauSo;
    }
}
