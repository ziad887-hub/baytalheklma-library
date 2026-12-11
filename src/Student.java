/**
 * Student extends Member.
 * Extra field: Grade from 1 to 12.
 * Maximum held: 3 items.
 */
public class Student extends Member {
    private final int grade;

    /**
     * Constructs a Student with the given details.
     *
     * @param membershipId positive membership ID
     * @param name not blank name
     * @param grade grade from 1 to 12
     */
    public Student(int membershipId, String name, int grade) {
        super(membershipId, name, "Student", 3);
        this.grade = grade;
    }

    /**
     * Returns text such as "Grade: 9".
     */
    @Override
    public String getExtraDetail() {
        return "Grade: " + grade;
    }
}