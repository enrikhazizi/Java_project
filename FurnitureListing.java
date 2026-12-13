public class FurnitureListing extends Listing {
    private final String material;

    public FurnitureListing(String title, double price, Condition condition, User seller, String material) {
        super(title, price, condition, seller);
        if (material == null || material.isBlank()) {
            throw new IllegalArgumentException("Material cannot be empty.");
        }
        this.material = material;
    }

    public String getMaterial() {
        return material;
    }

    @Override
    public String describe() {
        double suggested = getPrice() * getCondition().getPriceFactor();
        return String.format("[Furniture] %s | Material: %s | Condition: %s | Price: $%.2f (Suggested: $%.2f) | Seller: %s",
                getTitle(), material, getCondition(), getPrice(), suggested, getSeller().getName());
    }
}
