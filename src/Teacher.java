/**
 * Teacher extends Member.
 * Extra field: Department, not blank.
 * Maximum held: 5 items.
 */
public class Teacher extends Member {
    private final String department;

    /**
     * Constructs a Teacher with the given details.
     *
     * @param membershipId positive membership ID
     * @param name not blank name
     * @param department not blank department name
     */
    public Teacher(int membershipId, String name, String department) {
        super(membershipId, name, "Teacher", 5);
        this.department = department;
    }

    /**
     * Returns text such as "Department: Science".
     */
    @Override
    public String getExtraDetail() {
        return "Department: " + department;
    }
}