package De_mau.Cau_1;

import java.util.ArrayList;

public class Supermarket {

    public Supermarket(String supermarketName, ArrayList<Product> lstProduct) {
        this.supermarketName = supermarketName;
        this.lstProduct = lstProduct;
    }

    private String supermarketName;
    private ArrayList<Product> lstProduct;

    public void addProduct(String name, int quantity, double price) {
        Product product = new Product(name, quantity, price);
        lstProduct.add(product);
    }

    public String getSupermarketName() {
        return supermarketName;
    }

    public void setSupermarketName(String supermarketName) {
        this.supermarketName = supermarketName;
    }

    public ArrayList<Product> getLstProduct() {
        return lstProduct;
    }

    public void setLstProduct(ArrayList<Product> lstProduct) {
        this.lstProduct = lstProduct;
    }

    public double tinhTongGia() {
        double tong = 0;
        for (Product product : lstProduct) {
            tong += product.tinhGia();
        }
        return tong;
    }
}
