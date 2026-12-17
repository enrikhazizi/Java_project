public class BookListing extends Listing {
    private final String author;

    public BookListing(String title, double price, Condition condition, User seller, String author) {
        super(title, price, condition, seller);
        if (author == null || author.isBlank()) {
            throw new IllegalArgumentException("Author cannot be empty.");
        }
        this.author = author;
    }

    public String getAuthor() {
        return author;
    }

    @Override
    public String describe() {
        double suggested = getPrice() * getCondition().getPriceFactor();
        return String.format("[Book] %s | Author: %s | Condition: %s | Price: $%.2f (Suggested: $%.2f) | Seller: %s",
                getTitle(), author, getCondition(), getPrice(), suggested, getSeller().getName());
    }
}
