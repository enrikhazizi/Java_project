public enum Condition {
    NEW(1.0),
    GOOD(0.8),
    WORN(0.5);

    private final double priceFactor;

    Condition(double priceFactor) {
        this.priceFactor = priceFactor;
    }

    public double getPriceFactor(){
        return priceFactor;
    }
    
}
