public class offer {
    import java.util.Objects;

/** One buyer's offer on one listing. */
public class Offer {
    private final User buyer;
    private final double amount;
    private OfferStatus status;

    public Offer(User buyer, double amount) {
        if (buyer == null) {
            throw new IllegalArgumentException("Offer must have a buyer.");
        }
        if (amount <= 0) {
            throw new IllegalArgumentException("The offer must be more than 0.");
        }
        this.buyer = buyer;
        this.amount = amount;
        this.status = OfferStatus.PENDING;
    }

    public User getBuyer() {
        return buyer;
    }

    public double getAmount() {
        return amount;
    }

    public OfferStatus getStatus() {
        return status;
    }

    public void accept() {
        if (this.status != OfferStatus.PENDING) {
            throw new IllegalStateException("Only pending offers can be accepted.");
        }
        this.status = OfferStatus.ACCEPTED;
    }

    public void decline() {
        if (this.status == OfferStatus.PENDING) {
            this.status = OfferStatus.DECLINED;
        }
    }

    @Override
    public String toString() {
        return String.format("$%.2f by %s [%s]", amount, buyer.getName(), status);
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (!(o instanceof Offer)) return false;
        Offer offer = (Offer) o;
        return Double.compare(offer.amount, amount) == 0
                && Objects.equals(buyer, offer.buyer)
                && status == offer.status;
    }

    @Override
    public int hashCode() {
        return Objects.hash(buyer, amount, status);
    }
}
    
}
