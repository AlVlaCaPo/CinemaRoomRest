package cinema.service;

import cinema.dto.ReturnStatistics;
import cinema.exception.PasswordNotFoundException;
import cinema.exception.SeatAlreadyPurchasedException;
import cinema.exception.SeatOutOfBoundsException;
import cinema.exception.TicketNotFoundException;
import cinema.model.Cinema;
import cinema.model.PurchaseTicket;
import cinema.model.Seat;
import org.springframework.stereotype.Service;

import java.util.UUID;

@Service
public class CinemaService {

    private final Cinema cinema;

    public CinemaService() {
        this.cinema = new Cinema(9, 9);
    }

    public Cinema getCinemaInfo() {
        return this.cinema;
    }

    public PurchaseTicket purchaseSeat(int row, int column) {
        if (row < 1 || row > this.cinema.getRows() || column < 1 || column > this.cinema.getColumns()) {
            throw new SeatOutOfBoundsException("The number of a row or a column is out of bounds!");
        }

        String key = row + "-" + column;
        Seat seat = this.cinema.getSeatsMap().get(key);

        if (!seat.isAvailable()) {
            throw new SeatAlreadyPurchasedException("The ticket has been already purchased!");
        }

        seat.setAvailable(false);
        PurchaseTicket ticket = new PurchaseTicket(seat);
        this.cinema.addTicket(ticket);

        return ticket;
    }

    public Seat refundTicket(UUID token){
        if (this.cinema.getTickets().containsKey(token)){
            PurchaseTicket ticket = this.cinema.getTickets().get(token);
            Seat seat = ticket.getSeat();
            seat.setAvailable(true);
            this.cinema.refundTicket(token);
            return seat;
        }else{
            throw new TicketNotFoundException("Wrong token!");
        }
    }

    public ReturnStatistics getStatistics(String password){
        if(password == null || password.isBlank() || !password.equals("super_secret"))
            throw new PasswordNotFoundException("The password is wrong!");

        int income = cinema.getTickets().values().stream()
                .map(PurchaseTicket::getSeat)
                .map(Seat::getPrice)
                .reduce(0, Integer::sum);

        int purchased = cinema.getTickets().size();
        int avaible = cinema.getSeats().size() - purchased;
        return new ReturnStatistics(income, avaible, purchased);
    }


}
