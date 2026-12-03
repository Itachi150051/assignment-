//An instance field belongs to each object. Every object gets its own copy.
//while a static field belongs to the class itself, There is only one copy, shared by all objects.

public class EmployeeMain {
    public static void main(String[] args) {
        // One instance of each class
        Employee employee = new Employee("Alice", 1000);
        Manager manager = new Manager("Bob", 1000, 400);
        Intern intern = new Intern("Chantal", 1000);

        // describe() prints "name: pay"
        System.out.println("=== describe() ===");
        employee.describe();
        manager.describe();
        intern.describe();

        // monthlyPay() returns the pay as a number
        System.out.println("\n=== monthlyPay() ===");
        System.out.println("Employee pay: " + employee.monthlyPay());
        System.out.println("Manager pay:  " + manager.monthlyPay());
        System.out.println("Intern pay:   " + intern.monthlyPay());

        // All three can be stored together because Manager and Intern are Employees
        System.out.println("\n=== All together ===");
        Employee[] staff = { employee, manager, intern };
        double total = 0;
        for (Employee e : staff) {
            e.describe();
            total += e.monthlyPay();
        }
        System.out.println("Total monthly payroll: " + total);
    }
}