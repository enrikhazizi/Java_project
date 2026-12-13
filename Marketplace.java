import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;

public class Marketplace {
    private final List<User> users = new ArrayList<>();
    private final List<Listing> listings = new ArrayList<>();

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

    public Listing postBook(User seller, String title, double price,
                            Condition condition, String author) {
        return register(seller, new BookListing(title, price, condition, seller, author));
    }

    public Listing postElectronics(User seller, String title, double price,
                                   Condition condition, LocalDate warrantyDate) {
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
            case "book":
                return l instanceof BookListing;
            case "electronics":
                return l instanceof ElectronicsListing;
            case "furniture":
                return l instanceof FurnitureListing;
            default:
                throw new IllegalArgumentException("Unknown type: " + type);
        }
    }

    public int numberOf(Listing listing) {
        return listings.indexOf(listing) + 1;
    }

    public Listing getListing(int number) {
        if (number < 1 || number > listings.size()) {
            throw new IllegalArgumentException("No listing with number " + number + ".");
        }
        return listings.get(number - 1);
    }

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

    public List<Listing> listingsOf(User user) {
        return user.getListings();
    }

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
