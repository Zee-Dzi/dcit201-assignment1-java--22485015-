// Name: Zelda Dzifa Sefordzi
// Student ID: 22485015
// Question 3

public class PayrollTest {
    public static void main(String[] args) {
        Employee[] staff = {
            new Employee("Joan Anderson", "E001", 4000),
            new HourlyEmployee("Yvonne Mills", "H002", 20, 170),
            new CommissionEmployee("Amanda Chen", "C003", 1500, 20000, 0.05),
            new Intern("Sandra Jones", "I004")
        };

        for (Employee e : staff) {
            System.out.println(e);
        }
        System.out.printf("Total payroll: GHS %.2f%n", Payroll.totalPayroll(staff));
        System.out.printf("10%% bonus: GHS %.2f%n", Payroll.calculateBonus(staff[0]));
        System.out.printf("15%% bonus: GHS %.2f%n", Payroll.calculateBonus(staff[0], 15));
        for (Employee e : staff) {
            System.out.println(Payroll.describe(e));
        }
    }
}