import java.util.*;
public class Main {
    public static void main(String[] args) {
        List<Employee> employees = new ArrayList<>();
        employees.add(new Developer("ALICE", 6700));
        employees.add(new Manager("CARL", 15000));
        employees.add(new Developer("BOB", 4600));
        employees.add(new Manager("DANIEL", 2560));

        for (Employee employee : employees) {
            employee.giveRaise();
        }
        for (Employee employee : employees) {
            employee.printPayroll();
        }
        double total=0.0;
        for (Employee employee : employees) {
            total+=employee.salary;
        }
        System.out.printf("Total Company Payroll:$ %.2f%n",total);
    }
}