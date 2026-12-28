// Name: <Suad Huseini> | ID: <22462447> | Question 3: Polymorphism

public class PayrollTest {
    public static void main(String[] args) {
        Employee[] staff = {
            new Employee("Kofi Mensah", "STF001", 4500.0),
            new HourlyEmployee("Efua Owusu", "STF002", 25.0, 170.0),
            new CommissionEmployee("Yaw Darko", "STF003", 2000.0, 15000.0, 0.05),
            new Intern("Akua Serwaa", "STF004")
        };

        for (Employee e : staff) {
            System.out.println(e);
        }

        System.out.printf("%nTotal Payroll: GHS %.2f%n", Payroll.totalPayroll(staff));
        System.out.printf("10%% Bonus for %s: GHS %.2f%n", staff[0].getName(), Payroll.calculateBonus(staff[0]));
        System.out.printf("15%% Bonus for %s: GHS %.2f%n%n", staff[0].getName(), Payroll.calculateBonus(staff[0], 15.0));

        for (Employee e : staff) {
            System.out.println(Payroll.describe(e));
        }
    }
}