package strategy;

import enums.SeatType;

public interface PricingStrategy {
    double calculatePrice(SeatType type);
}