import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;

/**
 * The object the menu uses to post, browse, offer, and accept.
 * All validation and rules live here (or in the model classes), never in the menu.
 *
 * Listing numbers shown to the user are 1-based positions in the marketplace list.
 */
public class Marketplace {
    private final List<User> users = new ArrayList<>();
    private final List<Listing> listings = new ArrayList<>();

    // ---------- users ----------

    /** Returns the existing user with this name, or creates a new one. */
    public User loginOrRegister(String name) {
        if (name == null || name.isBlank()) {
            throw new IllegalArgumentException("Name cannot be empty.");
        }
        for (User u : users) {
            if (u.getName().equalsIgnoreCase(name.trim())) {
                return u;
            }
        }
        User created = new User(name);
        users.add(created);
        return created;
    }

    // ---------- 1. post a listing ----------

    public Listing postBook(User seller, String title, double price,
                            Condition condition, String author) {
        return register(seller, new BookListing(title, price, condition, seller, author));
    }

    public Listing postElectronics(User seller, String title, double price,
                                   Condition condition, LocalDate warrantyDate) {
        // ElectronicsListing enforces the warranty-date rule (throws IllegalArgumentException)
        return register(seller, new ElectronicsListing(title, price, condition, seller, warrantyDate));
    }

    public Listing postFurniture(User seller, String title, double price,
                                 Condition condition, String material) {
        return register(seller, new FurnitureListing(title, price, condition, seller, material));
    }

    private Listing register(User seller, Listing listing) {
        listings.add(listing);
        seller.addListing(listing);
        return listing;
    }

    // ---------- 2. browse by type ----------

    /** type: "book", "electronics" or "furniture". Only open listings are returned. */
    public List<Listing> browseByType(String type) {
        List<Listing> result = new ArrayList<>();
        for (Listing l : listings) {
            if (l.isOpen() && matchesType(l, type)) {
                result.add(l);
            }
        }
        return result;
    }

    private boolean matchesType(Listing l, String type) {
        switch (type.toLowerCase()) {
            case "book":        return l instanceof BookListing;
            case "electronics": return l instanceof ElectronicsListing;
            case "furniture":   return l instanceof FurnitureListing;
            default: throw new IllegalArgumentException("Unknown type: " + type);
        }
    }

    /** Position of a listing in the global list, as shown to the user (1-based). */
    public int numberOf(Listing listing) {
        return listings.indexOf(listing) + 1;
    }

    public Listing getListing(int number) {
        if (number < 1 || number > listings.size()) {
            throw new IllegalArgumentException("No listing with number " + number + ".");
        }
        return listings.get(number - 1);
    }

    // ---------- 3. make an offer ----------

    public Offer makeOffer(User buyer, int listingNumber, double amount) {
        Listing listing = getListing(listingNumber);
        if (!listing.isOpen()) {
            throw new IllegalStateException("That listing is closed.");
        }
        if (listing.getSeller() == buyer) {
            throw new IllegalArgumentException("You cannot offer on your own listing.");
        }
        if (amount <= 0) {
            throw new IllegalArgumentException("The offer must be more than 0.");
        }
        Offer offer = new Offer(buyer, amount);
        listing.addOffer(offer);
        return offer;
    }

    // ---------- 4. accept an offer ----------

    /**
     * Accepts one offer on the seller's own listing. The rule "accepting one offer
     * closes the listing and turns the others down" lives in Listing/Offer, not here.
     */
    public void acceptOffer(User seller, int listingNumber, int offerNumber) {
        Listing listing = getListing(listingNumber);
        if (listing.getSeller() != seller) {
            throw new IllegalArgumentException("That is not your listing.");
        }
        if (!listing.isOpen()) {
            throw new IllegalStateException("That listing is already closed.");
        }
        List<Offer> offers = listing.getOffers();
        if (offerNumber < 1 || offerNumber > offers.size()) {
            throw new IllegalArgumentException("No offer with number " + offerNumber + ".");
        }
        listing.acceptOffer(offers.get(offerNumber - 1));
    }

    // ---------- 5. my listings and offers ----------

    public List<Listing> listingsOf(User user) {
        return user.getListings();
    }

    /** Every listing that has at least one offer made by this user. */
    public List<Listing> listingsWithOffersFrom(User buyer) {
        List<Listing> result = new ArrayList<>();
        for (Listing l : listings) {
            for (Offer o : l.getOffers()) {
                if (o.getBuyer() == buyer) {
                    result.add(l);
                    break;
                }
            }
        }
        return result;
    }
}
