public class Employee {
    private String name;
    private int staffId;
    private float monthlySalary;

    public Employee(String name, int staffId, float monthlySalary) {
        this.name = name;
        this.staffId = staffId;
        this.monthlySalary = monthlySalary;
    }

    public String getName() {
        return name;
    }

    public int getStaffId() {
        return staffId;
    }

    public float getMonthlySalary() {
        return monthlySalary;
    }

    public double calculatePay() {
        return monthlySalary;
    }

    public String getRole() {
        return "Salaried";
    }

    @Override
    public String toString() {
        return "Staff ID: " + staffId
                + ", Name: " + name
                + ", Role: " + getRole()
                + ", Pay: " + calculatePay();
    }
}