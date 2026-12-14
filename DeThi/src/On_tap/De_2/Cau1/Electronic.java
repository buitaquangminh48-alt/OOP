package On_tap.De_2.Cau1;

public class Electronic extends Product {

    private int warranty;

    public Electronic(String id, String name, double price, int warranty) {
        super(id, name, price);
        this.warranty = warranty;
    }

    public int getWarranty() {
        return warranty;
    }

    public void setWarranty(int warranty) {
        this.warranty = warranty;
    }

    @Override
    public String toString() {
        return "Ma SP: " + getId()
                + ", Ten SP: " + getName()
                + ", Don gia: " + getPrice()
                + ", Bao hanh: " + warranty + " thang";
    }

}
