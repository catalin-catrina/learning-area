package dev.leo.sandbox.coffee;

public class StandardPricing implements PriceRule {

    @Override
    public int priceCents(Order order) {
        CupSize cupSize = order.size();
        int singleOrderFee = switch (cupSize) {
            case SMALL -> 900;
            case MEDIUM -> 1100;
            case LARGE -> 1300;
        };
        return singleOrderFee + (order.shots() - 1) * 150;
    }
}
