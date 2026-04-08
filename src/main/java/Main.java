public class Main {
    public static void main(String[] args) {

        DiscountService service = new DiscountService();

        double finalPrice = service.calculateDiscount(1000, 150, true, 20);

        System.out.println("Final Price: " + finalPrice);
    }
}