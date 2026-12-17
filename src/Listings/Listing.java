import java.util.ArrayList;
import java.util.List;


public abstract class Listing {
    private String title;
    private double price;
    private Condition condition;
    private User seller;
    private List<Offer> offers = new ArrayList<>();
    private boolean open = true;


    public Listing(String title, double price, Condition condition, User seller)
    {
        if (title == null || title.isBlank())
            throw new IllegalArgumentException("Title must not be empty");
        if (price <= 0)
            throw new IllegalArgumentException("Price can't be 0 or smaller");

        this.title = title;
        this.price = price;
        this.condition = condition;
        this.seller = seller;
    }
    
    public abstract String describe();

    public String getTitle() { return title; }
    public double getPrice() { return price; }
    public Condition getCondition() { return condition; }
    public User getSeller() { return seller; }
    public boolean isOpen() { return open; }
    public List<Offer> getOffers() { return offers; }

    public void addOffer(Offer offer) {
        offers.add(offer);
    }
    
    public void acceptOffer(Offer accepted){
        for (Offer offer : offers){
            if (offer == accepted)
                offer.accept();
            else
                offer.decline();
        }
        open = false;
    }
}
