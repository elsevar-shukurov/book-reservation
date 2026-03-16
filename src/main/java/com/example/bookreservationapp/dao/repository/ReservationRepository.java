package com.example.bookreservationapp.dao.repository;

import com.example.bookreservationapp.dao.entity.Reservation;
import com.example.bookreservationapp.dao.entity.User;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface ReservationRepository extends JpaRepository<Reservation,Integer> {

    Integer countByUserIdAndStatus(Integer userId, String status);
}
