import java.util.*;

class Employee {
    private String name;
    private int age;
    private double salary;

    public Employee(String name, int age, double salary) {
        this.name = name;
        this.age = age;
        this.salary = salary;
    }

    public String getName() {
        return name;
    }

    public int getAge() {
        return age;
    }

    public double getSalary() {
        return salary;
    }

    @Override
    public String toString() {
        return String.format("Employee{name='%s', age=%d, salary=%.2f}", name, age, salary);
    }

    public static void main(String[] args) {
        List<Employee> employees = Arrays.asList(
                new Employee("Shoeb", 28, 50000),
                new Employee("Abhi", 35, 60000),
                new Employee("Adarsh", 25, 45000),
                new Employee("Manas", 30, 70000));

        System.out.println("🔹 Sort by Name:");
        employees.stream()
                .sorted((e1, e2) -> e1.getName().compareTo(e2.getName()))
                .forEach(System.out::println);

        System.out.println("\n🔹 Sort by Age:");
        employees.stream()
                .sorted((e1, e2) -> Integer.compare(e1.getAge(), e2.getAge()))
                .forEach(System.out::println);

        System.out.println("\n🔹 Sort by Salary (Descending):");
        employees.stream()
                .sorted((e1, e2) -> Double.compare(e2.getSalary(), e1.getSalary()))
                .forEach(System.out::println);
    }
}
