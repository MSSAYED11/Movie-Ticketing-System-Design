import enums.SeatType;
import java.util.Arrays;
import java.util.List;
import model.Movie;
import model.Screen;
import model.Seat;
import model.Show;
import model.ShowSeat;
import service.BookingService;
import strategy.DefaultPricingStrategy;
import strategy.UpiPayment;
public class Main {

    public static void main(String[] args) {

        // Create seats
        Seat s1 = new Seat(1, SeatType.GOLD);
        Seat s2 = new Seat(2, SeatType.SILVER);

        List<Seat> seats = Arrays.asList(s1, s2);

        // Screen
        Screen screen = new Screen(1, seats);

        // Show seats
        ShowSeat ss1 = new ShowSeat(s1);
        ShowSeat ss2 = new ShowSeat(s2);

        List<ShowSeat> showSeats = Arrays.asList(ss1, ss2);

        // Movie
        Movie movie = new Movie(1, "Inception", 120);

        // Show
        Show show = new Show(1, movie, screen, showSeats);

        // Booking Service
        BookingService service = new BookingService(
                new DefaultPricingStrategy(),
                new UpiPayment()
        );

        // Book tickets
        service.bookTickets(1, show, Arrays.asList(ss1, ss2));

        System.out.println("Booking successful!");
    }
}