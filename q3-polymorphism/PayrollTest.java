// Gyimah Richard
// Student ID: 22486365
// Question 3: Polymorphism

public class PayrollTest {

    public static void main(String[] args) {

        Employee[] staff = {
            new Employee("Ama Mensah", "S001", 4000),
            new HourlyEmployee("Kofi Asare", "S002", 25, 180),
            new CommissionEmployee("Akua Osei", "S003", 2000, 10000, 0.05),
            new Intern("Kwame Boateng", "S004")
        };

        for (Employee e : staff) {
            System.out.println(e);
        }

        System.out.printf("Total payroll: GHS %.2f%n",
                Payroll.totalPayroll(staff));

        System.out.printf("Default bonus: GHS %.2f%n",
                Payroll.calculateBonus(staff[0]));

        System.out.printf("Custom bonus (15%%): GHS %.2f%n",
                Payroll.calculateBonus(staff[0], 15));

        System.out.println();

        for (Employee e : staff) {
            System.out.println(Payroll.describe(e));
        }
    }
}