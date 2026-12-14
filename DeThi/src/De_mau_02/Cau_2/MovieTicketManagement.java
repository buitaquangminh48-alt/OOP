package De_mau_02.Cau_2;

import java.util.ArrayList;
import java.util.Scanner;

public class MovieTicketManagement {
    public static IMovieTicket inputMovieTicket(Scanner sc) throws IllegalArgumentException {
        System.out.print("Nhập tiêu đề vé: ");
        String ticketTitle = sc.nextLine();

        System.out.print("Nhập giá vé: ");
        double price = Double.parseDouble(sc.nextLine());

        System.out.print("Nhập số lượng vé: ");
        int quantity = Integer.parseInt(sc.nextLine());

        System.out.print("Nhập số lượng diễn viên: ");
        int n = Integer.parseInt(sc.nextLine());
        ArrayList<Actor> lstActor = new ArrayList<>();
        for (int i = 0; i < n; i++) {
            System.out.println("Diễn viên thứ " + (i + 1));
            System.out.print("Nhập tên diên viên: ");
            String name = sc.nextLine();

            System.out.print("Nhập quốc tịch: ");
            String country = sc.nextLine();

            System.out.print("Nhập vai diễn: ");
            String role = sc.nextLine();

            lstActor.add(new Actor(name, country, role));
        }
        return new MovieTicket(ticketTitle, lstActor, price, quantity);
    }

    public static void outputMovieTicket(ArrayList<IMovieTicket> movieTickets) {
        for (IMovieTicket movieTicket : movieTickets) {
            System.out.println(movieTicket);
        }
    }

    public static void searchMovieTicket(ArrayList<IMovieTicket> movieTickets, String keyword) {
        for (IMovieTicket movieTicket : movieTickets) {
            if (movieTicket.getTicketTitle().toLowerCase().contains(keyword.toLowerCase())
                    || movieTicket.getListActorName().toLowerCase().contains(keyword.toLowerCase())) {
                System.out.println(movieTicket);
            }
        }
    }

    public static void sortMovieTicket(ArrayList<IMovieTicket> movieTickets) {
        movieTickets.sort((m1, m2) -> Double.compare(m2.getPrice(), m1.getPrice()));
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        ArrayList<IMovieTicket> movieTickets = new ArrayList<>();

        while (true) {
            System.out.println("\n========== MENU ==========");
            System.out.println("1. Thêm mới thông tin đối tượng");
            System.out.println("2. In danh sách đối tượng");
            System.out.println("3. Tìm tất cả đối tượng chứa tên nhập từ bàn phím (không phân biệt hoa\n" + //
                    "thường)");
            System.out.println("4. Sắp xếp danh sách giảm dần theo giá ");
            System.out.println("0. Thoát chương trình");
            System.out.print("Chọn: ");
            int chon = Integer.parseInt(sc.nextLine());

            if (chon == 1) {
                try {
                    movieTickets.add(inputMovieTicket(sc));
                    System.out.println("Thêm vé thành công!");
                } catch (IllegalArgumentException e) {
                    System.out.println("Dữ liệu không hợp lê: " + e.getMessage());
                }
            } else if (chon == 2) {
                outputMovieTicket(movieTickets);
            } else if (chon == 3) {
                System.out.print("Nhập keyword(tên diễn viên hoặc tiêu đề vé): ");
                String keyword = sc.nextLine();
                searchMovieTicket(movieTickets, keyword);
            } else if (chon == 4) {
                sortMovieTicket(movieTickets);
                outputMovieTicket(movieTickets);
            } else if (chon == 0) {
                System.out.println("Thoát chương trình");
                return;
            } else {
                System.out.println("Dữ liệu không hợp lệ, chọn lại!");
            }
        }
    }
}
