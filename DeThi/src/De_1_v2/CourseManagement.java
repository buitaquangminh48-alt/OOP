package De_1_v2;

import java.util.ArrayList;
import java.util.Scanner;

public class CourseManagement {
    public static ICourse inputCourse(Scanner sc) throws IllegalArgumentException {
        System.out.print("Nhập tên khóa học: ");
        String courseTitle = sc.nextLine();

        System.out.print("Nhập học phí: ");
        double price = Double.parseDouble(sc.nextLine());
        while (price <= 0) {
            System.out.print("Học phí phải lớn hơn 0! Nhập lại: ");
            price = Double.parseDouble(sc.nextLine());
        }

        System.out.print("Nhập số lượng học viên: ");
        int quantity = Integer.parseInt(sc.nextLine());
        while (quantity < 0) {
            System.out.print("Số lượng học viên không được âm! Nhập lại: ");
            quantity = Integer.parseInt(sc.nextLine());
        }

        // Nhập thông tin của giảng viên
        ArrayList<Instructor> instructors = new ArrayList<>();

        System.out.print("Nhập số lượng giảng viên: ");
        int n = Integer.parseInt(sc.nextLine());
        while (n <= 0) {
            System.out.print("Số lượng giảng viên phải lớn hơn 0! Nhập lại: ");
            n = Integer.parseInt(sc.nextLine());
        }

        for (int i = 0; i < n; i++) {
            System.out.print("Nhập tên giảng viên: ");
            String name = sc.nextLine();

            System.out.print("Nhập email: ");
            String email = sc.nextLine();

            System.out.print("Nhập học vị (Master/PhD): ");
            String degree = sc.nextLine();

            instructors.add(new Instructor(name, email, degree));
        }

        return new Course(courseTitle, instructors, price, quantity);
    }

    // In danh sách đối tượng
    public static void outputCourse(ArrayList<ICourse> courses) {
        for (ICourse course : courses) {
            System.out.println(course);
        }
    }

    // Tìm tất cả đối tượng chứa từ khóa nhập từ bàn phím (không phân biệt hoa
    // thường)
    public static void searchCourse(ArrayList<ICourse> courses, String keyword) {
        for (ICourse course : courses) {
            if (course.getCourseTitle().toLowerCase().contains(keyword.toLowerCase())
                    || course.getListInstructorName().toLowerCase().contains(keyword.toLowerCase())) {
                System.out.println(course);
            }
        }
    }

    public static void sortCourse(ArrayList<ICourse> courses) {
        courses.sort((c1, c2) -> Double.compare(c2.getPrice(), c1.getPrice()));
    }

    public static void main(String[] args) throws IllegalArgumentException {
        Scanner sc = new Scanner(System.in);

        ArrayList<ICourse> courses = new ArrayList<>();

        while (true) {
            System.out.println("\n========== MENU ==========");
            System.out.println("1. Thêm mới thông tin đối tượng");
            System.out.println("2. In danh sách đối tượng ");
            System.out.println("3. Tìm tất cả đối tượng chứa từ khóa nhập từ bàn phím (không phân\n" + //
                    "biệt hoa thường)");
            System.out.println("4. Sắp xếp danh sách khóa học giảm dần theo học phí");
            System.out.println("0. Thoát chương trình");
            System.out.print("Chọn: ");
            int chon = Integer.parseInt(sc.nextLine());

            if (chon == 1) {
                try {
                    courses.add(inputCourse(sc));
                    System.out.println("Thêm khóa học thành công!");
                } catch (IllegalArgumentException e) {
                    System.out.println("Dữ liệu không hợp lệ: " + e.getMessage());
                }
            } else if (chon == 2) {
                outputCourse(courses);
            } else if (chon == 3) {
                System.out.print("Nhập từ khóa (course tiltle): ");
                String keyword = sc.nextLine();
                searchCourse(courses, keyword);
            } else if (chon == 4) {
                sortCourse(courses);
                outputCourse(courses);
            } else if (chon == 0) {
                System.out.println("Thoát chương trình");
                return;
            } else {
                System.out.println("Lựa chọn không hợp lệ, nhập lại!");
            }
        }
    }
}
