package Practice;

public class NoDiscountPolicy implements DiscountPolicy {
    @Override
    public Money apply(Money basePrice) {
        return basePrice;
    }
}
