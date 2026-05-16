package B3;

public class Main {
    public static void main(String[] args) {
        Student student1 = new Student("S001", "Alice Johnson", 20, 3.75);
        Student student2 = new Student("S002", "Bob Smith", 22, 3.60);
        Student student3 = new Student("S003", "Charlie Brown", 19, 3.90);

        System.out.println("----- LIST OF STUDENTS -----");
        student1.printInfo();
        System.out.println();
        student2.printInfo();
        System.out.println();
        student3.printInfo();

        System.out.printf("\nTotal number of students: %d\n", Student.count);
    }
}
