/**
 * Member is the parent class for Student and Teacher.
 * It stores common information:
 * - Membership ID (positive) and name (not blank).
 * - Type name and borrowing limit, supplied by the child class.
 * - Number of items currently held, starting at 0.
 */
public abstract class Member {
    private final int membershipId;
    private final String name;
    private final String typeName;
    private final int borrowingLimit;
    private int heldCount;

    /**
     * Constructs a Member with the given details.
     *
     * @param membershipId positive membership ID
     * @param name not blank name
     * @param typeName the member type name (e.g., "Student", "Teacher")
     * @param borrowingLimit maximum number of items this member can hold
     */
    protected Member(int membershipId, String name, String typeName, int borrowingLimit) {
        this.membershipId = membershipId;
        this.name = name;
        this.typeName = typeName;
        this.borrowingLimit = borrowingLimit;
        this.heldCount = 0;
    }

    /**
     * Returns the membership ID of this member.
     */
    public int getMembershipId() {
        return membershipId;
    }

    /**
     * Returns the name of this member.
     */
    public String getName() {
        return name;
    }

    /**
     * Returns the type name of this member.
     */
    public String getTypeName() {
        return typeName;
    }

    /**
     * Returns the borrowing limit for this member.
     */
    public int getBorrowingLimit() {
        return borrowingLimit;
    }

    /**
     * Returns the number of items currently held by this member.
     */
    public int getHeldCount() {
        return heldCount;
    }

    /**
     * Returns true when the held count is below the limit; otherwise false.
     */
    public boolean canBorrow() {
        return heldCount < borrowingLimit;
    }

    /**
     * Increases the count by one after a successful loan.
     */
    public void addBorrowed() {
        this.heldCount++;
    }

    /**
     * Decreases the count by one after a valid return; never makes it negative.
     */
    public void removeBorrowed() {
        if (heldCount > 0) {
            this.heldCount--;
        }
    }

    /**
     * Returns one line showing type, ID, name, extra detail, and held count
     * out of the limit. Uses getExtraDetail() for the extra detail.
     * Does not print.
     */
    public String getSummary() {
        return String.format("%s | %d | %s | %s | Held: %d/%d",
                typeName, membershipId, name, getExtraDetail(), heldCount, borrowingLimit);
    }

    /**
     * Member's getExtraDetail() returns empty text; Student and Teacher override it.
     * Description methods return text, not print it.
     *
     * @return empty text for the base Member class
     */
    public String getExtraDetail() {
        return "";
    }
}