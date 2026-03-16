package com.example.bookreservationapp.controller;

import com.example.bookreservationapp.dao.entity.Reservation;
import com.example.bookreservationapp.service.ReservationService;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;

@RestController
@RequiredArgsConstructor
@RequestMapping("/reservation")
public class ReservationController {

    private final ReservationService reservationService;

    @PostMapping
    public void createReservation(@RequestParam Integer userId,
                                  @RequestParam Integer bookId){
        reservationService.createReservation(userId, bookId);

    }
    @PatchMapping
    public void  updateReservation(@RequestParam Integer userId,
                                   @RequestParam Integer reservationId){
        reservationService.approveReservation(userId, reservationId);
    }



}
