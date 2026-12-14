package De_mau.Cau_2;

public class Customer {
    @Override
    public String toString() {
        return "Customer[name=" + name + ", email=" + email + ", membershipRank=" + membershipRank + "]";
    }

    public Customer(String name, String email, String membershipRank) {
        this.name = name;
        this.email = email;
        this.membershipRank = membershipRank;
    }

    private String name;
    private String email;
    private String membershipRank;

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

    public String getMembershipRank() {
        return membershipRank;
    }

    public void setMembershipRank(String membershipRank) {
        this.membershipRank = membershipRank;
    }
}
