import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

public class DiscountServiceTest {

    DiscountService service = new DiscountService();

    @Test
    void testNoDiscount() {
        assertEquals(1000, service.calculateDiscount(1000, 50, false, 0));
    }

    @Test
    void testFestiveDiscount() {
        assertEquals(900, service.calculateDiscount(1000, 50, true, 0));
    }

    @Test
    void testAllDiscounts() {
        double result = service.calculateDiscount(1000, 200, true, 20);
        assertTrue(result < 900);
    }
}