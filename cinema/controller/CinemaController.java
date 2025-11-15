package cinema.controller;

import cinema.dto.ReturnRequest;
import cinema.dto.ReturnResponse;
import cinema.dto.ReturnStatistics;
import cinema.model.Cinema;
import cinema.model.PurchaseTicket;
import cinema.model.Seat;
import cinema.service.CinemaService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

@RestController
public class CinemaController {

    private final CinemaService cinemaService;

    @Autowired
    public CinemaController(CinemaService cinemaService) {
        this.cinemaService = cinemaService;
    }

    @GetMapping("/seats")
    public Cinema getCinema() {
        return cinemaService.getCinemaInfo();
    }

    @GetMapping("/stats")
    public ReturnStatistics getStatistics(@RequestParam(defaultValue = "") String password){
        return cinemaService.getStatistics(password);
    }

    @PostMapping("/purchase")
    public PurchaseTicket purchaseSeat(@RequestBody Seat seatRequest) {
        return cinemaService.purchaseSeat(seatRequest.getRow(), seatRequest.getColumn());
    }

    @PostMapping("/return")
    public ReturnResponse returnTicket(@RequestBody ReturnRequest request) {
        Seat refundedSeat = cinemaService.refundTicket(request.getToken());
        return new ReturnResponse(refundedSeat);
    }

}
