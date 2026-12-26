package t3;

import java.util.HashSet;
import java.util.Set;

public class Student {
    private final int id;
    private final String name;
    private final String email;

    public Student(int id, String name, String email) {
        this.id = id;
        this.name = name;
        this.email = email;
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (o == null || this.getClass() != o.getClass()) return false;
        Student student = (Student) o;
        return this.id == student.id;
    }

    @Override
    public int hashCode() {
        return Integer.hashCode(id);
    }

    static void main() {
        Student student1 = new Student(1, "Amil", "amil@gmail.com");
        Student student2 = new Student(1, "Murad", "murad@gmail.com");
        Set<Student> students = new HashSet<>();
        students.add(student1);
        students.add(student2);
        System.out.println("equals: " + student1.equals(student2));
        System.out.println("Hashset size: " + students.size());
    }
}
