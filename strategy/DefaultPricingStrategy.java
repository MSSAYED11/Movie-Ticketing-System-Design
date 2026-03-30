package strategy;

import enums.SeatType;

public class DefaultPricingStrategy implements PricingStrategy {

    public double calculatePrice(SeatType type) {
        switch (type) {
            case GOLD: return 200;
            case PLATINUM: return 300;
            case SILVER: return 150;
            default: return 100;
        }
    }
}