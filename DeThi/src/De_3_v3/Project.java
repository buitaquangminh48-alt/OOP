package De_3_v3;

import java.util.ArrayList;

public class Project implements IProject {
    @Override
    public String toString() {
        return "Project [projectTitle=" + projectTitle + ", listDeveloper=[" + getListDeveloperName() + "], price="
                + price
                + ", quantity=" + quantity + "]";
    }

    @Override
    public String getListDeveloperName() {
        StringBuilder names = new StringBuilder();
        for (int i = 0; i < listDeveloper.size(); i++) {
            if (i > 0) {
                names.append(", ");
            }
            names.append(listDeveloper.get(i).getName());
        }
        return names.toString();
    }

    public Project(String projectTitle, ArrayList<Developer> listDeveloper, double price, int quantity) {
        this.projectTitle = projectTitle;
        this.listDeveloper = listDeveloper;
        this.price = price;
        this.quantity = quantity;
    }

    private String projectTitle;
    private ArrayList<Developer> listDeveloper;
    private double price;
    private int quantity;

    public String getProjectTitle() {
        return projectTitle;
    }

    public void setProjectTitle(String projectTitle) {
        this.projectTitle = projectTitle;
    }

    public ArrayList<Developer> getListDeveloper() {
        return listDeveloper;
    }

    public void setListDeveloper(ArrayList<Developer> listDeveloper) {
        this.listDeveloper = listDeveloper;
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
