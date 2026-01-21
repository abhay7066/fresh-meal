package com.brevitaz.FreshMeal.entities;

import jakarta.persistence.*;

import java.time.LocalDateTime;
import java.time.LocalTime;

@Entity
public class Orders {

    @Id
    @GeneratedValue(strategy = GenerationType.AUTO)
    private Long id ;

    @ManyToOne
    private Parent createdBy;

    @ManyToOne
    private School deliveredTo;

    private LocalDateTime dateTime;
    private LocalTime expectedDeliveryTime ;
    @Enumerated(EnumType.STRING)
    private OrderStatus status ;



    public enum OrderStatus{
        CREATED,
        CONFIRMED,
        CANCELLED
    }

}
