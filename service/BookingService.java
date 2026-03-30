package service;

import booking.Booking;
import enums.SeatStatus;
import model.Show;
import model.ShowSeat;
import strategy.PaymentStrategy;
import strategy.PricingStrategy;

import java.util.List;

public class BookingService {

    private PricingStrategy pricingStrategy;
    private PaymentStrategy paymentStrategy;

    public BookingService(PricingStrategy pricingStrategy, PaymentStrategy paymentStrategy) {
        this.pricingStrategy = pricingStrategy;
        this.paymentStrategy = paymentStrategy;
    }

    public Booking bookTickets(int bookingId, Show show, List<ShowSeat> seatsToBook) {

        double totalAmount = 0;

        // Step 1: Validate
        for (ShowSeat seat : seatsToBook) {
            if (seat.getStatus() != SeatStatus.AVAILABLE) {
                throw new RuntimeException("Seat not available");
            }
        }

        // Step 2: Price
        for (ShowSeat seat : seatsToBook) {
            totalAmount += pricingStrategy.calculatePrice(seat.getSeat().getType());
        }

        // Step 3: Mark booked
        for (ShowSeat seat : seatsToBook) {
            seat.setStatus(SeatStatus.BOOKED);
        }

        // Step 4: Payment
        paymentStrategy.pay(totalAmount);

        return new Booking(bookingId, show, seatsToBook);
    }
}