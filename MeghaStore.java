public class MeghaStore {

    public enum DiscountType {
        Standard,
        Seasonal,
        Weight;
    }

    public static double getDiscountedPrice(double cartWeight, double totalPrice, DiscountType discountType) {
        switch (discountType) {
            case Standard:
                return totalPrice * 0.94;
            case Seasonal:
                return totalPrice * 0.88;
            case Weight:
                return (cartWeight > 10) ? totalPrice * 0.82 : totalPrice * 0.94;
            default:
                throw new IllegalArgumentException("Unknown discount type");
        }
    }


    public static void main(String[] args) {
        System.out.println(getDiscountedPrice(12, 100, DiscountType.Weight));
    }
}