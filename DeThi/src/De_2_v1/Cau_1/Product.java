package De_2_v1.Cau_1;

import java.util.ArrayList;
import java.text.DecimalFormat;

public class Product implements IProduct {
    @Override
    public String toString() {
        DecimalFormat df = new DecimalFormat();
        return "Product [productTitle=" + productTitle + ", listSupplier=[" + getListSupplierName() + "], price="
                + df.format(price)
                + ", quantity=" + quantity + "]";
    }

    public Product(String productTitle, ArrayList<Supplier> listSupplier, double price, int quantity) {
        this.productTitle = productTitle;
        this.listSupplier = listSupplier;
        this.price = price;
        this.quantity = quantity;
    }

    @Override
    public String getListSupplierName() {
        StringBuilder names = new StringBuilder();
        for (int i = 0; i < listSupplier.size(); i++) {
            if (i > 0) {
                names.append(", ");
            }
            names.append(listSupplier.get(i).getName());
        }
        return names.toString();
    }

    private String productTitle;
    private ArrayList<Supplier> listSupplier;
    private double price;
    private int quantity;

    public String getProductTitle() {
        return productTitle;
    }

    public void setProductTitle(String productTitle) {
        this.productTitle = productTitle;
    }

    public ArrayList<Supplier> getListSupplier() {
        return listSupplier;
    }

    public void setListSupplier(ArrayList<Supplier> listSupplier) {
        this.listSupplier = listSupplier;
    }

    public double getPrice() {
        return price;
    }

    public void setPrice(double price) {
        this.price = price;
    }

    public int getQuantity() {
        return quantity;
    }

    public void setQuantity(int quantity) {
        this.quantity = quantity;
    }
}
