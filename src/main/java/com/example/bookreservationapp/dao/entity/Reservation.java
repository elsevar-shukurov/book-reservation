package com.example.bookreservationapp.dao.entity;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.time.LocalDateTime;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Entity
@Table(name="reservations")
public class Reservation {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer id;

    @Column(name= "user_id")
    private Integer userId;

    @Column(name= "book_id")
    private Integer bookId;

    private String status;

    @Column(name="created_at")
    private LocalDateTime createdAt=LocalDateTime.now();

}
