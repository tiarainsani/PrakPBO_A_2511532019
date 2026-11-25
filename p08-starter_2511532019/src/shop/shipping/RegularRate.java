package shop.shipping;

public class RegularRate implements ShippingRate {
    private final long ratePerKg;

    public RegularRate(long ratePerKg) {
        if (ratePerKg < 0) {
            throw new IllegalArgumentException("Tarif per kg tidak boleh negatif: " + ratePerKg);
        }
        this.ratePerKg = ratePerKg;
    }

    @Override
    public long costFor(int grams) {
        if (grams <= 0) {
            return 0L;
        }
        long kg = (grams + 999L) / 1000L;
        return kg * ratePerKg;
    }
}