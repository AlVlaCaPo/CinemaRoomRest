package cinema.dto;

import cinema.model.Seat;
import com.fasterxml.jackson.annotation.JsonProperty;

public class ReturnResponse {

    @JsonProperty("ticket")
    private final Seat ticket;

    public ReturnResponse(Seat ticket) {
        this.ticket = ticket;
    }

    public Seat getTicket() {
        return ticket;
    }
}
