import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

/** A student who holds their own listings. */
public class User {
    private final String name;
    private final List<Listing> listings = new ArrayList<>();

    public User(String name) {
        if (name == null || name.isBlank()) {
            throw new IllegalArgumentException("Name cannot be empty.");
        }
        this.name = name.trim();
    }

    public String getName() {
        return name;
    }

    public void addListing(Listing listing) {
        listings.add(listing);
    }

    /** Read-only view so only the User can change its own list. */
    public List<Listing> getListings() {
        return Collections.unmodifiableList(listings);
    }

    @Override
    public String toString() {
        return name;
    }
}
