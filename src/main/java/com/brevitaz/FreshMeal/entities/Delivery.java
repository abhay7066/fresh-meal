package com.brevitaz.FreshMeal.entities;

import jakarta.persistence.*;

import java.time.LocalDate;
import java.time.LocalTime;

@Entity
public class Delivery {

    @Id
    @GeneratedValue(strategy = GenerationType.AUTO)
    private Long id ;
    @Enumerated(EnumType.STRING)
    private DeliveryStatus Status ;

    @ManyToOne(optional = false)
    private Orders order;

    @ManyToOne
    private Meal meal ;

    private LocalTime pickupTime ;
    private LocalTime expectedDeliveryTime;
    private LocalTime deliveryTime ;
    private LocalDate deliveryDate ;

    @ManyToOne
    private DeliveryPartner deliveryPartner ;

    public enum DeliveryStatus {
        ASSIGNED,
        PREPARING,
        PICKED_UP,
        OUT_FOR_DELIVERY,
        DELIVERED,
        FAILED
    }
}
