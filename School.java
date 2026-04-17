package school.management.system;

import java.util.List;

/**
 * Created by Ticoh Dallo.
 * School keeps track of teachers, students and finances.
 */
public class School {

    private final List<Teacher> teachers;
    private final List<Student> students;
    private static int totalMoneyEarned;
    private static int totalMoneySpent;

    /**
     * Creates a new school object.
     *
     * @param teachers list of teachers in the school.
     * @param students list of students in the school.
     */
    public School(List<Teacher> teachers, List<Student> students) {
        this.teachers = teachers;
        this.students = students;
        totalMoneyEarned = 0;
        totalMoneySpent = 0;
    }

    public List<Teacher> getTeachers() {
        return teachers;
    }

    public void addTeacher(Teacher teacher) {
        teachers.add(teacher);
    }

    public List<Student> getStudents() {
        return students;
    }

    public void addStudent(Student student) {
        students.add(student);
    }

    public int getTotalMoneyEarned() {
        return totalMoneyEarned;
    }

    public int getTotalMoneySpent() {
        return totalMoneySpent;
    }

    public static void updateTotalMoneyEarned(int moneyEarned) {
        totalMoneyEarned += moneyEarned;
    }

    /**
     * Updates money spent and reduces available money accordingly.
     *
     * @param moneySpent salary/expenses paid by the school.
     */
    public static void updateTotalMoneySpent(int moneySpent) {
        totalMoneySpent += moneySpent;
        totalMoneyEarned -= moneySpent;
    }
}
