package B3;

public class Student {
    private String id;
    private String fullName;
    private int age;
    private double gpa;
    public static int count;
    private final double MIN_GPA = 0.00;
    private final double MAX_GPA = 4.00;

    public Student() {
        count++;
    }

    public Student(String id, String fullName, int age, double gpa) {
        this();
        this.id = id;
        this.fullName = fullName;
        this.age = age;
        this.gpa = gpa;
    }

    public void printInfo() {
        System.out.printf("ID: %s\n", id);
        System.out.printf("Full Name: %s\n", fullName);
        System.out.printf("Age: %d\n", age);
        System.out.printf("GPA: %.2f\n", gpa);
    }
}
