package De_1_v2;

public class Instructor {
    @Override
    public String toString() {
        return "Instructor [name=" + name + ", email: " + email + ", degree=" + degree + "]";
    }

    public Instructor(String name, String email, String degree) {
        this.name = name;
        this.email = email;
        this.degree = degree;
    }

    private String name;
    private String email;
    private String degree;

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    public String getDegree() {
        return degree;
    }

    public void setDegree(String degree) {
        this.degree = degree;
    }
}
