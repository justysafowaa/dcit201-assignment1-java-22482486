public class PayrollTest {
    public static void main(String[] args) {
        Employee[] staff = {
                new Employee("Kwame Mensah", 101, 4500.0f),
                new HourlyEmployee("Ama Boateng", 102, 50.0, 175.0),
                new CommissionEmployee("Kojo Owusu", 103, 2000.0f, 15000.0, 0.05),
                new Intern("Esi Appiah", 104)
        };

        for (Employee emp : staff) {
            System.out.println(emp);
            System.out.println("  " + Payroll.describe(emp));
            System.out.println("  Default bonus (10%): " + Payroll.calculateBonus(emp));
            System.out.println("  Custom bonus (15%): " + Payroll.calculateBonus(emp, 15.0));
        }

        System.out.println("Total Payroll: " + Payroll.totalPayroll(staff));
    }
}
