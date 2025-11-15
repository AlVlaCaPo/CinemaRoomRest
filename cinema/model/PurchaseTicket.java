package cinema.model;

import com.fasterxml.jackson.annotation.JsonProperty;

import java.time.Instant;
import java.util.UUID;

public class PurchaseTicket {

    private final UUID token;

    @JsonProperty("ticket")
    private final Seat seat;

    @JsonProperty(access = JsonProperty.Access.WRITE_ONLY)
    private final Instant datePurchase;

    public PurchaseTicket(Seat seat){
        this.token = UUID.randomUUID();
        this.seat = seat;
        this.datePurchase = Instant.now();
    }

    public UUID getToken() {
        return this.token;
    }

    public Seat getSeat(){
        return this.seat;
    }

    public Instant getDatePurchase() {
        return this.datePurchase;
    }

}
