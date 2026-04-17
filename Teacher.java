package school.management.system;

/**
 * Represents a teacher and salary state.
 */
public class Teacher {

    private final int id;
    private final String name;
    private int salary;
    private int salaryEarned;

    public Teacher(int id, String name, int salary) {
        this.id = id;
        this.name = name;
        this.salary = salary;
        this.salaryEarned = 0;
    }

    public int getId() {
        return id;
    }

    public String getName() {
        return name;
    }

    public int getSalary() {
        return salary;
    }

    public void setSalary(int salary) {
        this.salary = salary;
    }

    public int getSalaryEarned() {
        return salaryEarned;
    }

    /**
     * Receives salary and updates school spending.
     *
     * @param salary amount received.
     */
    public void receiveSalary(int salary) {
        salaryEarned += salary;
        School.updateTotalMoneySpent(salary);
    }

    @Override
    public String toString() {
        return "Teacher name: " + name + ", total salary earned $" + salaryEarned;
    }
}
