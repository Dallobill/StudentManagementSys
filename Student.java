package school.management.system;

/**
 * Created by Ticoh Dallo.
 * This class is responsible for keeping track of student data and fees.
 */
public class Student {

    private final int id;
    private final String name;
    private int grade;
    private int feesPaid;
    private final int feesTotal;

    /**
     * Creates a new student by initializing fields.
     * Fees for every student are $30k yearly.
     *
     * @param id student id (unique).
     * @param name student name.
     * @param grade student grade.
     */
    public Student(int id, String name, int grade) {
        feesPaid = 0;
        this.feesTotal = 30000;
        this.id = id;
        this.name = name;
        this.grade = grade;
    }

    public void setGrade(int grade) {
        this.grade = grade;
    }

    /**
     * Adds payment to fees paid and updates school earnings.
     *
     * @param fees amount paid.
     */
    public void payFees(int fees) {
        feesPaid += fees;
        School.updateTotalMoneyEarned(fees);
    }

    public int getId() {
        return id;
    }

    public String getName() {
        return name;
    }

    public int getGrade() {
        return grade;
    }

    public int getFeesPaid() {
        return feesPaid;
    }

    public int getFeesTotal() {
        return feesTotal;
    }

    public int getRemainingFees() {
        return feesTotal - feesPaid;
    }

    @Override
    public String toString() {
        return "Student's name: " + name + ", total fees paid so far $" + feesPaid;
    }
}
