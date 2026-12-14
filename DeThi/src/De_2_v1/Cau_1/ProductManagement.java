package De_2_v1.Cau_1;

import java.util.ArrayList;
import java.util.Scanner;

public class ProductManagement {

    public static IProduct inputProduct(Scanner sc) {
        System.out.println("Nhập tên sản phẩm: ");
        String productTitle = sc.nextLine();

        System.out.println("Nhập giá: ");
        double price = Double.parseDouble(sc.nextLine());

        System.out.println("Nhập số lượng: ");
        int quantity = Integer.parseInt(sc.nextLine());

        ArrayList<Supplier> dsSupplier = new ArrayList<>();
        System.out.println("Nhập số lượng nhà cung cấp: ");
        int n = Integer.parseInt(sc.nextLine());

        for (int i = 0; i < n; i++) {
            System.out.println("Nhập tên nhà cung cấp: ");
            String name = sc.nextLine();

            System.out.println("Nhập email: ");
            String email = sc.nextLine();

            System.out.println("Nhập quốc tịch: ");
            String country = sc.nextLine();

            dsSupplier.add(new Supplier(name, email, country));
        }
        return new Product(productTitle, dsSupplier, price, quantity);
    }

    public static void outputProduct(ArrayList<IProduct> products) {
        for (IProduct product : products) {
            System.out.println(product);
        }
    }

    public static void searchProduct(ArrayList<IProduct> products, String keyword) {
        for (IProduct product : products) {
            if (product.getListSupplierName().toLowerCase().contains(keyword.toLowerCase())
                    || product.getProductTitle().toLowerCase().contains(keyword.toLowerCase())) {
                System.out.println(product);
            }
        }
    }

    public static void sortProdutc(ArrayList<IProduct> products) {
        products.sort((p1, p2) -> Double.compare(p2.getPrice(), p1.getPrice()));
        outputProduct(products);
    }

    public static void main(String[] args) throws IllegalArgumentException {
        Scanner sc = new Scanner(System.in);
        ArrayList<IProduct> products = new ArrayList<>();

        while (true) {
            System.out.println("\n========== MENU ===========");
            System.out.println("1. Thêm mới thông tin đối tượng");
            System.out.println("2. In danh sách đối tượng ");
            System.out.println("3. Tìm tất cả đối tượng chứa từ khóa nhập từ bàn phím (không phân\n" + //
                    "biệt hoa thường) ");
            System.out.println("4. Sắp xếp danh sách sản phẩm giảm dần theo giá bán");
            System.out.println("0. Thoát chương trình");
            System.out.println("Chọn: ");

            try {
                int chon = Integer.parseInt(sc.nextLine());

                if (chon == 1) {
                    try {
                        products.add(inputProduct(sc));
                        System.out.println("Thêm sản phẩm thành công!");
                    } catch (IllegalArgumentException e) {
                        System.out.println("Dữ liệu không hợp lệ: " + e.getMessage());
                    }
                } else if (chon == 2) {
                    outputProduct(products);
                } else if (chon == 3) {
                    System.out.println("Nhập keyword: ");
                    String keyword = sc.nextLine();
                    searchProduct(products, keyword);
                } else if (chon == 4) {
                    sortProdutc(products);
                } else if (chon == 0) {
                    return;
                } else {
                    System.out.println("Lựa chọn không hợp lệ, chọn lại!");
                }
            } catch (IllegalArgumentException e) {
                System.out.println("Dữ liệu không hợp lệ: " + e.getMessage());
            }
        }
    }
}
