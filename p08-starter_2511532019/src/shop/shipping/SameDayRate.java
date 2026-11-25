package shop.shipping;

public class SameDayRate implements ShippingRate {
    private static final long BASE_FEE = 25_000L;
    private static final long EXTRA_PER_KG = 10_000L;

    @Override
    public long costFor(int grams) {
        if (grams <= 0) {
            return 0L;
        }
        long kg = (grams + 999L) / 1000L;
        if (kg <= 3L) {
            return BASE_FEE;
        }
        long extraKg = kg - 3L;
        return BASE_FEE + (extraKg * EXTRA_PER_KG);
    }
}