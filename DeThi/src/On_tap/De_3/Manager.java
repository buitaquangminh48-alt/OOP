package On_tap.De_3;

public class Manager extends Employee {

    private double allowance;

    public Manager(String id, String name, double baseSalary, double allowance) {
        super(id, name, baseSalary);
        this.allowance = allowance;
    }

    public double getAllowance() {
        return allowance;
    }

    public void setAllowance(double allowance) {
        this.allowance = allowance;
    }

    @Override
    public String toString() {
        return "Manager [id=" + getId() + ", name=" + getName() + ", base salary=" + getBaseSalary() + ", allowance=" +
                allowance + "]";
    }
}
