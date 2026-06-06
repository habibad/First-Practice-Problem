//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
class Employee{
    private String name;
    private double salary;


    public Employee() {
        System.out.println("Employee default constructor is execute");
    }

    public Employee(String name, double salary){
        this();
        System.out.println("Employee is execute");
        System.out.println(name);


        this.name = name;
        this.salary = salary;
    }

    public void setName(String name) {
        this.name = name;
    }

    public void setSalary(double salary) {
        this.salary = salary;
    }

    public String getName() {
        return name;
    }

    public double getSalary() {
        return salary;
    }

    public void getDetails(){
        System.out.println("Name: "+ name + ", salary is: "+ salary);
    }
}

class Manager extends Employee{
    private String department;
    public Manager(String name, double salary, String department){
        super(name, salary);
        this.department = department;

    }

    @Override
    public void getDetails(){
        System.out.println("Name: "+ getName() + ", salary is: "+ getSalary() +" Department is: " + department);
    }

    public void show(){
        System.out.println("show method is calling from manager");
    }
}

public class Main {
    public static void main(String[] args) {
        Employee emp = new Employee();
        emp.setName("Alice");
        emp.setSalary(50000);
        emp.getDetails();

        Employee mgr = new Manager("Bob", 80000, "IT");
        ((Manager) mgr).show();
    }
}