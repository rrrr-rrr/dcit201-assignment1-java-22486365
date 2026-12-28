// Gyimah Richard
// Student ID: 22486365
// Question 3: Polymorphism

public class Payroll {

    public static double totalPayroll(Employee[] staff) {
        double total = 0.0;

        for (Employee e : staff) {
            total += e.calculatePay();
        }

        return total;
    }

    public static double calculateBonus(Employee e) {
        return calculateBonus(e, 10);
    }

    public static double calculateBonus(Employee e, double percent) {
        return e.calculatePay() * percent / 100;
    }

    public static String describe(Employee e) {

        if (e instanceof HourlyEmployee hourly) {
            return e.getName() + " worked "
                    + hourly.getHoursWorked() + " hours.";
        }

        if (e instanceof CommissionEmployee commission) {
            return e.getName() + " sold GHS "
                    + commission.getSalesTotal() + ".";
        }

        return e.getName() + " is on a fixed amount.";
    }
}