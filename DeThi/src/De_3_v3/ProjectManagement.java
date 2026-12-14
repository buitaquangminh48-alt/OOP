package De_3_v3;

import java.util.ArrayList;
import java.util.Scanner;

public class ProjectManagement {
    public static IProject inputProject(Scanner sc) {
        System.out.println("nhap ten project: ");
        String projectTitle = sc.nextLine();

        System.out.println("nhap gia: ");
        double price = Double.parseDouble(sc.nextLine());

        System.out.println("nhap so luong: ");
        int quantity = Integer.parseInt(sc.nextLine());

        System.out.println("nhap so luong developer: ");
        int n = Integer.parseInt(sc.nextLine());
        ArrayList<Developer> developers = new ArrayList<>();
        for (int i = 0; i < n; i++) {
            System.out.println("nhap ten developer: ");
            String name = sc.nextLine();

            System.out.println("nhap email: ");
            String email = sc.nextLine();

            System.out.println("nhap vai tro (Frontend/Backend/DevOps): ");
            String role = sc.nextLine();

            developers.add(new Developer(name, email, role));

        }
        return new Project(projectTitle, developers, price, quantity);
    }

    public static void outputProject(ArrayList<IProject> projects) {
        for (IProject project : projects) {
            System.out.println(project);
        }
    }

    public static void searchProject(String keyword, ArrayList<IProject> projects) {
        for (IProject project : projects) {
            if (project.getListDeveloperName().toLowerCase().contains(keyword.toLowerCase())
                    || project.getProjectTitle().toLowerCase().contains(keyword.toLowerCase())) {
                System.out.println(project);
            }
        }
    }

    public static void sortProject(ArrayList<IProject> projects) {
        projects.sort((p1, p2) -> Double.compare(p2.getPrice(), p1.getPrice()));
        outputProject(projects);
    }

    public static void main(String[] args) throws IllegalArgumentException {
        Scanner sc = new Scanner(System.in);
        ArrayList<IProject> projects = new ArrayList<>();
        while (true) {
            System.out.println("\n========== MENU ===========");
            System.out.println("1. them moi doi tuong");
            System.out.println("2. in danh sach doi tuong");
            System.out.println("3. tim tat car doi tuong chua tu khoa nhap tu ban phim");
            System.out.println("4. sap xep danh sach du an giam dan theo ngan sach");
            System.out.println("0. thoat");
            System.out.println("chon: ");

            try {
                int chon = Integer.parseInt(sc.nextLine());
                if (chon == 1) {
                    projects.add(inputProject(sc));
                    System.out.println("them project thanh cong!");
                } else if (chon == 2) {
                    outputProject(projects);
                } else if (chon == 3) {
                    System.out.println("nhap keyword: ");
                    String keyword = sc.nextLine();
                    searchProject(keyword, projects);
                } else if (chon == 4) {
                    sortProject(projects);
                } else if (chon == 0) {
                    return;
                } else {
                    System.out.println("lua chon ko hop le, chon lai!");
                }
            } catch (IllegalArgumentException e) {
                System.out.println("du lieu ko hop le: " + e.getMessage());
            }
        }
    }
}
