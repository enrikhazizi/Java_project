import java.time.LocalDate;

/** An electronics listing. It describes itself in its own way and needs a warranty date. */
public class ElectronicsListing extends Listing {
    private final LocalDate warrantyDate;

    public ElectronicsListing(String title, double price, Condition condition,
                              User seller, LocalDate warrantyDate) {
        super(title, price, condition, seller);
        if (warrantyDate == null) {
            throw new IllegalArgumentException("Electronics listing requires a warranty date.");
        }
        if (warrantyDate.isBefore(LocalDate.now())) {
            throw new IllegalArgumentException("Warranty date cannot be in the past.");
        }
        this.warrantyDate = warrantyDate;
    }

    public LocalDate getWarrantyDate() {
        return warrantyDate;
    }

    @Override
    public String describe() {
        double suggested = getPrice() * getCondition().getPriceFactor();
        return String.format("[Electronics] %s | Condition: %s | Price: $%.2f (Suggested: $%.2f) | Warranty until: %s | Seller: %s",
                getTitle(), getCondition(), getPrice(), suggested, warrantyDate, getSeller().getName());
    }
}