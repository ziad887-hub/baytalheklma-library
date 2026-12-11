/**
 * DVD extends LibraryItem.
 * Extra field: Duration in minutes, greater than 0.
 * Late fee: EGP 1.00 per day.
 */
public class DVD extends LibraryItem {
    private final int durationMinutes;

    /**
     * Constructs a DVD with the given details.
     *
     * @param catalogueId positive catalogue ID
     * @param title not blank title
     * @param durationMinutes duration in minutes greater than 0
     */
    public DVD(int catalogueId, String title, int durationMinutes) {
        super(catalogueId, title, "DVD", 1.00);
        this.durationMinutes = durationMinutes;
    }

    /**
     * Returns text such as "Duration: 90 minutes".
     */
    @Override
    public String getExtraDetail() {
        return "Duration: " + durationMinutes + " minutes";
    }
}