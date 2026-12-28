// Name: <Suad HUSEINI> | ID: <22462447> | Question 3: Polymorphism

public class Payroll {
    public static double totalPayroll(Employee[] staff) {
        double total = 0.0;
        if (staff != null) {
            for (Employee e : staff) {
                if (e != null) {
                    total += e.calculatePay();
                }
            }
        }
        return total;
    }

    public static double calculateBonus(Employee e) {
        return e.calculatePay() * 0.10;
    }

    public static double calculateBonus(Employee e, double percent) {
        return e.calculatePay() * (percent / 100.0);
    }

    public static String describe(Employee e) {
        if (e instanceof HourlyEmployee h) {
            return e.getName() + " (Hourly) worked " + h.getHoursWorked() + " hours.";
        } else if (e instanceof CommissionEmployee c) {
            return e.getName() + " (Commission) sold GHS " + String.format("%.2f", c.getSalesTotal()) + ".";
        } else {
            return e.getName() + " (" + e.getRole() + ") is on a fixed amount of GHS "
                    + String.format("%.2f", e.calculatePay()) + ".";
        }
    }
}