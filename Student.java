import java.util.*;

class Student {
    private String name;
    private int marks;

    public Student(String name, int marks) {
        this.name = name;
        this.marks = marks;
    }

    public String getName() {
        return name;
    }

    public int getMarks() {
        return marks;
    }

    @Override
    public String toString() {
        return name + " (" + marks + ")";
    }

    public static void main(String[] args) {
        List<Student> students = Arrays.asList(
                new Student("Abhi", 80),
                new Student("Kunal", 65),
                new Student("Rahul", 92),
                new Student("Raj", 70),
                new Student("Vishal", 88));

        System.out.println("🔹 Students scoring above 75, sorted by marks:");
        students.stream()
                .filter(s -> s.getMarks() > 75)
                .sorted((s1, s2) -> Integer.compare(s1.getMarks(), s2.getMarks()))
                .map(Student::getName)
                .forEach(System.out::println);
    }
}
