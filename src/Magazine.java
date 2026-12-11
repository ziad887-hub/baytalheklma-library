/**
 * Magazine extends LibraryItem.
 * Extra field: Issue number, greater than 0.
 * Late fee: EGP 0.25 per day.
 */
public class Magazine extends LibraryItem {
    private final int issueNumber;

    /**
     * Constructs a Magazine with the given details.
     *
     * @param catalogueId positive catalogue ID
     * @param title not blank title
     * @param issueNumber issue number greater than 0
     */
    public Magazine(int catalogueId, String title, int issueNumber) {
        super(catalogueId, title, "Magazine", 0.25);
        this.issueNumber = issueNumber;
    }

    /**
     * Returns text such as "Issue: 12".
     */
    @Override
    public String getExtraDetail() {
        return "Issue: " + issueNumber;
    }
}