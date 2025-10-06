abstract class Employee {
    protected String name;
    protected double salary;
    public Employee(String name, double salary) {
        this.name = name;
        this.salary = salary;
    }
    public abstract void giveRaise();
    public void printPayroll(){
        System.out.printf("Name: %-8s Salary: $ %.1f%n", name, salary);
    }

}