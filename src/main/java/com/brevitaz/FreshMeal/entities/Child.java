package com.brevitaz.FreshMeal.entities;

import jakarta.persistence.*;

import java.util.List;

@Entity
public class Child {

    @Id
    @GeneratedValue(strategy = GenerationType.AUTO)
    private Long id ;

    @ManyToMany(mappedBy = "children")
    private List<Parent> parent ;

    @ManyToOne
    private School school ;

}
