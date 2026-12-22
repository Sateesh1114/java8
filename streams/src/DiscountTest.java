public class DiscountTest {

    Discount d = d -> d * 0.5;

  /*  Discount d1 = new Discount() {
        @Override
        public Double apply(Double d) {
            return d * 0.2;
        }
    };
*/
    static void main() {
        DiscountTest discountTest = new DiscountTest();
        System.out.println(discountTest.d.apply(100.0));
    }
}
