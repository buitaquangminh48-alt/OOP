package De_mau_02;

import java.text.DecimalFormat;

public class Car {
    @Override
    public String toString() {
        DecimalFormat df = new DecimalFormat();

        return "Car [name=" + name + ", quantity=" + quantity + ", price=" + df.format(price) + "]";
    }

    public Car(String name, int quantity, double price) {
        this.name = name;
        this.quantity = quantity;
        this.price = price;
    }

    private String name;
    private int quantity;
    private double price;

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public int getQuantity() {
        return quantity;
    }

    public void setQuantity(int quantity) {
        this.quantity = quantity;
    }

    public double getPrice() {
        return price;
    }

    public void setPrice(double price) {
        this.price = price;
    }

    public double giaTriTonKho() {
        return getPrice() * getQuantity();
    }
}
