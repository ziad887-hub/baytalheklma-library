/**
 * Book extends LibraryItem.
 * Extra field: Author, not blank.
 * Late fee: EGP 0.50 per day.
 */
public class Book extends LibraryItem {
    private final String author;

    /**
     * Constructs a Book with the given details.
     *
     * @param catalogueId positive catalogue ID
     * @param title not blank title
     * @param author not blank author name
     */
    public Book(int catalogueId, String title, String author) {
        super(catalogueId, title, "Book", 0.50);
        this.author = author;
    }

    /**
     * Returns text such as "Author: R. Martin".
     */
    @Override
    public String getExtraDetail() {
        return "Author: " + author;
    }
}