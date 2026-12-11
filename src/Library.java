/**
 * Library manages the item catalogue and member register.
 * It applies rules that involve both an item and a member.
 */
public class Library {
    private final LibraryItem[] items = new LibraryItem[10];
    private int itemCount = 0;
    private final Member[] members = new Member[10];
    private int memberCount = 0;

    /**
     * Registers a new item in the library.
     * Checks valid details, available space, and unique positive ID.
     * Returns true on success; false with explanation, storing nothing.
     */
    public boolean addItem(LibraryItem item) {
        if (itemCount >= 10) {
            System.out.println("Error: Item array is full. Cannot add more items.");
            return false;
        }
        if (findItem(item.getCatalogueId()) != null) {
            System.out.println("Error: Item with ID " + item.getCatalogueId() + " already exists.");
            return false;
        }
        items[itemCount++] = item;
        System.out.println("Item added successfully: " + item.getSummary());
        return true;
    }

    /**
     * Registers a new member in the library.
     * Checks valid details, available space, and unique positive ID.
     * Returns true on success; false with explanation, storing nothing.
     */
    public boolean registerMember(Member member) {
        if (memberCount >= 10) {
            System.out.println("Error: Member array is full. Cannot add more members.");
            return false;
        }
        if (findMember(member.getMembershipId()) != null) {
            System.out.println("Error: Member with ID " + member.getMembershipId() + " already exists.");
            return false;
        }
        members[memberCount++] = member;
        System.out.println("Member added successfully: " + member.getSummary());
        return true;
    }

    /**
     * Finds an item by its catalogue ID.
     * Returns the matching object, or null if none exists.
     */
    public LibraryItem findItem(int id) {
        for (int i = 0; i < itemCount; i++) {
            if (items[i].getCatalogueId() == id) {
                return items[i];
            }
        }
        return null;
    }

    /**
     * Finds a member by their membership ID.
     * Returns the matching object, or null if none exists.
     */
    public Member findMember(int id) {
        for (int i = 0; i < memberCount; i++) {
            if (members[i].getMembershipId() == id) {
                return members[i];
            }
        }
        return null;
    }

    /**
     * Borrows an item to a member.
     * Checks that both exist, the item is available, and member.canBorrow() is true.
     * Then calls item.borrowBy(memberId), increases the member count once, and returns true.
     * If any check fails, explains why, returns false, and changes neither record.
     */
    public boolean borrowItem(int memberId, int itemId) {
        LibraryItem item = findItem(itemId);
        Member member = findMember(memberId);

        if (item == null) {
            System.out.println("Error: Item with ID " + itemId + " not found.");
            return false;
        }

        if (member == null) {
            System.out.println("Error: Member with ID " + memberId + " not found.");
            return false;
        }

        if (!item.isAvailable()) {
            System.out.println("Error: Item with ID " + itemId + " is already borrowed.");
            return false;
        }

        if (!member.canBorrow()) {
            System.out.println("Error: Member with ID " + memberId + " has reached borrowing limit.");
            return false;
        }

        if (item.borrowBy(memberId)) {
            member.addBorrowed();
            System.out.println("Successfully borrowed " + item.getSummary());
            return true;
        }
        return false;
    }

    /**
     * Returns an item to a member.
     * Checks both IDs, nonnegative late days, and that the member currently holds the item.
     * Then calculates the fee, calls item.returnBy(memberId), decreases the member count once,
     * and returns the fee as a double.
     * Zero late days returns 0.00. A wrong member, an available item, or another failed check
     * prints a reason, returns -1, and changes neither record. The held count must always match
     * the items showing that member ID as borrower.
     */
    public double returnItem(int memberId, int itemId, int daysLate) {
        LibraryItem item = findItem(itemId);
        Member member = findMember(memberId);

        if (item == null) {
            System.out.println("Error: Item with ID " + itemId + " not found.");
            return -1;
        }

        if (member == null) {
            System.out.println("Error: Member with ID " + memberId + " not found.");
            return -1;
        }

        if (daysLate < 0) {
            System.out.println("Error: Late days must be nonnegative.");
            return -1;
        }

        if (item.getCurrentBorrowerMemberId() != memberId) {
            System.out.println("Error: Member with ID " + memberId + " does not hold this item.");
            return -1;
        }

        double fee = item.calculateLateFee(daysLate);
        if (item.returnBy(memberId)) {
            member.removeBorrowed();
            System.out.printf("Item returned. Late fee: EGP %.2f%n", fee);
            return fee;
        }
        return -1;
    }

    /**
     * Displays all items.
     * Shows type, ID, title, extra detail, and availability or borrower ID.
     * Shows a helpful message for an empty array.
     */
    public void displayItems() {
        if (itemCount == 0) {
            System.out.println("No items in the library.");
            return;
        }
        System.out.println("Library Items:");
        for (int i = 0; i < itemCount; i++) {
            System.out.println(items[i].getSummary());
        }
    }

    /**
     * Displays all members.
     * Shows type, ID, name, extra detail, and held count out of the limit.
     * Shows a helpful message for an empty array.
     */
    public void displayMembers() {
        if (memberCount == 0) {
            System.out.println("No members in the library.");
            return;
        }
        System.out.println("Library Members:");
        for (int i = 0; i < memberCount; i++) {
            System.out.println(members[i].getSummary());
        }
    }
}