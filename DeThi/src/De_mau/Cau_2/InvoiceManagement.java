package De_mau.Cau_2;

import java.util.ArrayList;
import java.util.Scanner;

public class InvoiceManagement {
    public static IInvoice inputInvoice(Scanner sc) {
        System.out.println("nhap invoice title: ");
        String invoiceTitle = sc.nextLine();

        System.out.println("nhap gia: ");
        double price = Double.parseDouble(sc.nextLine());

        System.out.println("nhap so luong: ");
        int quantity = Integer.parseInt(sc.nextLine());

        System.out.println("nhap so luong customers: ");
        int n = Integer.parseInt(sc.nextLine());
        ArrayList<Customer> customers = new ArrayList<>();
        for (int i = 0; i < n; i++) {
            System.out.println("nhap ten khach hang: ");
            String name = sc.nextLine();

            System.out.println("nhap email: ");
            String email = sc.nextLine();

            System.out.println("nhap membership rank (vip, gold, silver): ");
            String membershipRank = sc.nextLine();

            customers.add(new Customer(name, email, membershipRank));
        }
        return new Invoice(invoiceTitle, customers, price, quantity);
    }

    public static void outputInvoice(ArrayList<IInvoice> iInvoices) {
        for (IInvoice iInvoice : iInvoices) {
            System.out.println(iInvoice);
        }
    }

    public static void searchInvoice(ArrayList<IInvoice> iInvoices, String keyword) {
        for (IInvoice iInvoice : iInvoices) {
            if (iInvoice.getInvoiceTitle().toLowerCase().contains(keyword.toLowerCase())
                    || iInvoice.getListCustomerName().toLowerCase().contains(keyword.toLowerCase())) {
                System.out.println(iInvoice);
            }
        }
    }

    public static void sortInvoice(ArrayList<IInvoice> iInvoices) {
        iInvoices.sort((i1, i2) -> Double.compare(i2.getPrice(), i1.getPrice()));
        outputInvoice(iInvoices);
    }

    public static void main(String[] args) throws IllegalArgumentException {
        Scanner sc = new Scanner(System.in);
        ArrayList<IInvoice> iInvoices = new ArrayList<>();
        while (true) {
            System.out.println("\n========== menu ==========");
            System.out.println("1. them doi tuong");
            System.out.println("2. in danh sach");
            System.out.println("3. tim tat ca doi tyong chua ten nhap tu ban phim");
            System.out.println("4. sap xep danh sach giam dan theo gia");
            System.out.println("0. thoat");
            System.out.println("chon: ");
            try {
                int chon = Integer.parseInt(sc.nextLine());
                if (chon == 1) {
                    try {
                        iInvoices.add(inputInvoice(sc));
                        System.out.println("them invoice thanh cong!");
                    } catch (IllegalArgumentException e) {
                        System.out.println("du lieu ko hop le: " + e.getMessage());
                    }
                } else if (chon == 2) {
                    outputInvoice(iInvoices);
                } else if (chon == 3) {
                    System.out.println("nhap keyword: ");
                    String keyword = sc.nextLine();
                    searchInvoice(iInvoices, keyword);
                } else if (chon == 4) {
                    sortInvoice(iInvoices);
                } else if (chon == 0) {
                    return;
                } else {
                    System.out.println("lua chon ko hop le, nhap lai!");
                }
            } catch (IllegalArgumentException e) {
                System.out.println("du lieu ko hop le: " + e.getMessage());
            }
        }
    }
}
