package De_1_v2;

import java.util.ArrayList;

public class Course implements ICourse {

    @Override
    public String toString() {
        return "Course[courseTitle=" + courseTitle
                + ", instructors=[" + getListInstructorName()
                + "], price=" + price
                + ", quantity=" + quantity + "]";
    }

    // Liệt kê tên của các giảng viên dạy cho khóa học này
    @Override
    public String getListInstructorName() {
        StringBuilder names = new StringBuilder();
        for (int i = 0; i < listInstructor.size(); i++) {
            if (i > 0) {
                names.append(",");
            }
            names.append(listInstructor.get(i).getName());
        }
        return names.toString();
    }

    public Course(String courseTitle, ArrayList<Instructor> listInstructor, double price, int quantity)
            throws IllegalArgumentException {
        this.courseTitle = courseTitle;
        this.listInstructor = listInstructor;
        if (price <= 0) {
            throw new IllegalArgumentException("Giá phải lớn 0!");
        } else {
            this.price = price;
        }
        if (quantity < 0) {
            throw new IllegalArgumentException("Số lượng học viên phải lớn 0!");
        } else {
            this.quantity = quantity;
        }
    }

    private String courseTitle;
    private ArrayList<Instructor> listInstructor;
    private double price;
    private int quantity;

    public String getCourseTitle() {
        return courseTitle;
    }

    public void setCourseTitle(String courseTitle) {
        this.courseTitle = courseTitle;
    }

    public ArrayList<Instructor> getListInstructor() {
        return listInstructor;
    }

    public void setListInstructor(ArrayList<Instructor> listInstructor) {
        this.listInstructor = listInstructor;
    }

    public double getPrice() {
        return price;
    }

    public void setPrice(double price) {
        if (price <= 0) {
            throw new IllegalArgumentException("Giá phải lớn 0!");
        }
        this.price = price;
    }

    public int getQuantity() {
        return quantity;
    }

    public void setQuantity(int quantity) {
        if (quantity < 0) {
            throw new IllegalArgumentException("Số lượng học viên phải lớn 0!");
        }
        this.quantity = quantity;
    }
}
