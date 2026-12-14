package De_mau_02.Cau_2;

public class Actor {
    @Override
    public String toString() {
        return "Actor [name=" + name + ", country=" + country + ", role=" + role + "]";
    }

    public Actor(String name, String country, String role) {
        this.name = name;
        this.country = country;
        this.role = role;
    }

    private String name;
    private String country;
    private String role;

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getCountry() {
        return country;
    }

    public void setCountry(String country) {
        this.country = country;
    }

    public String getRole() {
        return role;
    }

    public void setRole(String role) {
        this.role = role;
    }
}
