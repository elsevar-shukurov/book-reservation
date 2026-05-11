package com.example.bookreservationapp.service;

import com.example.bookreservationapp.dao.entity.Book;
import com.example.bookreservationapp.dao.entity.Reservation;
import com.example.bookreservationapp.dao.entity.User;
import com.example.bookreservationapp.dao.repository.BookRepository;
import com.example.bookreservationapp.dao.repository.ReservationRepository;
import com.example.bookreservationapp.dao.repository.UserRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
@RequiredArgsConstructor
public class ReservationService {
    private final ReservationRepository reservationRepository;
    private final BookRepository bookRepository;
    private final UserRepository userRepository;

    @Transactional
    public void createReservation(Integer userId, Integer bookId){
        User user= userRepository.findById(userId).orElse(null);

        if(user.getActive()==false){
            throw new RuntimeException("User is not active.");
        }


        Book book= bookRepository.findById(bookId).orElse(null);

        if(book.getAvailableCopies()<0){
            throw new RuntimeException("Book has no available copies.");
        }

        if(countApprovedReservations(userId)>=3){
            throw new RuntimeException("User has passed limit");
        }


        Reservation reservation=new Reservation();
        reservation.setBookId(bookId);
        reservation.setUserId(userId);
        reservation.setStatus("PENDING");

        reservationRepository.save(reservation);
    }

    public void approveReservation(Integer userId, Integer reservationId){
        Reservation reservation=reservationRepository.
                findById(reservationId).orElse(null);

        User user=userRepository.findById(userId).orElse(null);

        if(user.getActive()==false){
            throw new RuntimeException("User is not active.");
        }

        if(user.getRole().compareTo("ADMIN")==0){
            throw new RuntimeException("User role is not allowed.");
        }
        if(reservation.getStatus().equals("APPROVED")){
            throw new RuntimeException("Reservation has already been approved.");
        }
        reservation.setStatus("APPROVED");
        reservationRepository.save(reservation);

        Book book= bookRepository.findById(
                reservation.getBookId()).orElse(null);

        book.setAvailableCopies(book.getAvailableCopies()-1);
        bookRepository.save(book);

    }

    public Integer countApprovedReservations(Integer userId){
        return reservationRepository.
                countByUserIdAndStatus(userId, "APPROVED");
    }

}
