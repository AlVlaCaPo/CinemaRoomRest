package cinema.model;

import com.fasterxml.jackson.annotation.JsonIgnore;
import com.fasterxml.jackson.annotation.JsonProperty;

import java.util.*;

public class Cinema {
    private final int rows;
    private final int columns;
    private final Map<String, Seat> seats = new LinkedHashMap<>();

    @JsonProperty(access = JsonProperty.Access.WRITE_ONLY)
    private Map<UUID, PurchaseTicket> tickets = new HashMap<>();

    public Cinema(int rows, int columns) {
        this.rows = rows;
        this.columns = columns;
        for (int i = 1; i <= rows; i++) {
            for (int j = 1; j <= columns; j++) {
                String key = i + "-" + j;
                this.seats.put(key, new Seat(i, j));
            }
        }
    }

    public void addTicket(PurchaseTicket ticket){
        this.tickets.put(ticket.getToken(), ticket);
    }

    public void refundTicket(UUID token){
        this.tickets.remove(token);
    }

    public int getRows() {
        return rows;
    }

    public int getColumns() {
        return columns;
    }

    public Collection<Seat> getSeats() {
        return seats.values();
    }

    @JsonIgnore
    public Map<String, Seat> getSeatsMap() {
        return seats;
    }

    @JsonIgnore
    public Map<UUID, PurchaseTicket> getTickets() {
        return tickets;
    }
}
