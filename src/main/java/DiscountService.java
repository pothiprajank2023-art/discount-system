public class DiscountService {

    public double calculateDiscount(double price, int stock, boolean festive, int purchases) {

        double discount = 0;

        if (festive) discount += 10;
        if (stock > 100) discount += 5;
        if (purchases > 10) discount += 7;

        return price - (price * discount / 100);
    }
}