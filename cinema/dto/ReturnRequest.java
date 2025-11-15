package cinema.dto;

import java.util.UUID;

public class ReturnRequest {
    private UUID token;

    public ReturnRequest() {
    }

    public ReturnRequest(UUID token) {
        this.token = token;
    }

    public UUID getToken() {
        return token;
    }

    public void setToken(UUID token) {
        this.token = token;
    }
}
