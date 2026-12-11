/**
 * LibraryItem is the abstract parent class for all library items.
 * It cannot be created directly. Book, Magazine, and DVD extend it.
 *
 * Stores common information:
 * - Catalogue ID (positive) and title (not blank).
 * - Type name and daily late fee, supplied by the child class.
 * - Current borrower member ID. Use 0 when the item is available.
 */
public abstract class LibraryItem {
    private final int catalogueId;
    private final String title;
    private final String typeName;
    private final double dailyLateFee;
    private int currentBorrowerMemberId; // 0 when available

    /**
     * Constructs a LibraryItem with the given details.
     *
     * @param catalogueId positive catalogue ID
     * @param title not blank title
     * @param typeName the item type name
     * @param dailyLateFee the daily late fee in EGP
     */
    protected LibraryItem(int catalogueId, String title, String typeName, double dailyLateFee) {
        this.catalogueId = catalogueId;
        this.title = title;
        this.typeName = typeName;
        this.dailyLateFee = dailyLateFee;
        this.currentBorrowerMemberId = 0;
    }

    /**
     * Returns the catalogue ID of this item.
     */
    public int getCatalogueId() {
        return catalogueId;
    }

    /**
     * Returns the title of this item.
     */
    public String getTitle() {
        return title;
    }

    /**
     * Returns the type name of this item (e.g., "Book", "Magazine", "DVD").
     */
    public String getTypeName() {
        return typeName;
    }

    /**
     * Returns the daily late fee for this item in EGP.
     */
    public double getDailyLateFee() {
        return dailyLateFee;
    }

    /**
     * Returns the current borrower member ID (0 if available).
     */
    public int getCurrentBorrowerMemberId() {
        return currentBorrowerMemberId;
    }

    /**
     * Returns true when the item is available (borrower ID is 0).
     */
    public boolean isAvailable() {
        return currentBorrowerMemberId == 0;
    }

    /**
     * Records that the given member has borrowed this item.
     * Returns true only if the item is available. Otherwise returns false
     * without changing the item.
     *
     * @param memberId the member's ID (must be positive)
     * @return true if borrowed successfully, false otherwise
     */
    public boolean borrowBy(int memberId) {
        if (isAvailable()) {
            this.currentBorrowerMemberId = memberId;
            return true;
        }
        return false;
    }

    /**
     * Clears the borrower ID and returns true only if this member currently holds the item.
     * Otherwise returns false without changing it.
     *
     * @param memberId the member's ID
     * @return true if returned successfully, false otherwise
     */
    public boolean returnBy(int memberId) {
        if (currentBorrowerMemberId == memberId) {
            this.currentBorrowerMemberId = 0;
            return true;
        }
        return false;
    }

    /**
     * Returns the late fee for the given number of late days.
     * Zero days gives 0.00.
     *
     * @param daysLate the number of late days (must be nonnegative)
     * @return the calculated late fee in EGP
     */
    public double calculateLateFee(int daysLate) {
        if (daysLate < 0) daysLate = 0;
        return dailyLateFee * daysLate;
    }

    /**
     * Returns one line showing type, ID, title, extra detail, and availability
     * or borrower ID. Uses the child's getExtraDetail() for that detail.
     */
    public String getSummary() {
        if (isAvailable()) {
            return String.format("%s | %d | %s | %s | Available", typeName, catalogueId, title, getExtraDetail());
        } else {
            return String.format("%s | %d | %s | %s | Borrower: %d", typeName, catalogueId, title, getExtraDetail(), currentBorrowerMemberId);
        }
    }

    /**
     * Declares getExtraDetail() abstract here; each child supplies its own text.
     * Description methods return text, not print it.
     *
     * @return the extra detail specific to this item type
     */
    public abstract String getExtraDetail();
}