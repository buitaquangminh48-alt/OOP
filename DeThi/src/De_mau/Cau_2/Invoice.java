package De_mau.Cau_2;

import java.util.ArrayList;

public class Invoice implements IInvoice {

    @Override
    public String toString() {
        return "Invoice [invoiceTitle=" + invoiceTitle + ", listCustomer=[" + getListCustomerName() + "], price="
                + price
                + ", quantity=" + quantity + "]";
    }

    @Override
    public String getListCustomerName() {
        StringBuilder names = new StringBuilder();
        for (int i = 0; i < listCustomer.size(); i++) {
            if (i > 0) {
                names.append(", ");
            }
            names.append(listCustomer.get(i).getName());
        }
        return names.toString();
    }

    public Invoice(String invoiceTitle, ArrayList<Customer> listCustomer, double price, int quantity) {
        this.invoiceTitle = invoiceTitle;
        this.listCustomer = listCustomer;
        this.price = price;
        this.quantity = quantity;
    }

    private String invoiceTitle;
    private ArrayList<Customer> listCustomer;
    private double price;
    private int quantity;

    public String getInvoiceTitle() {
        return invoiceTitle;
    }

    public void setInvoiceTitle(String invoiceTitle) {
        this.invoiceTitle = invoiceTitle;
    }

    public ArrayList<Customer> getListCustomer() {
        return listCustomer;
    }

    public void setListCustomer(ArrayList<Customer> listCustomer) {
        this.listCustomer = listCustomer;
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
