package com.brevitaz.FreshMeal.entities;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.util.List;

@NoArgsConstructor
@AllArgsConstructor
@Data
@Entity
public class    Parent extends User {

//    @Id
//    @GeneratedValue(strategy = GenerationType.AUTO)
//    private Long id ;
//    private String name ;
    private String relationType;
//    @Column(unique = true)
//    private int phon;
//    @Column(unique = true)
//    private String email ;
//    private String address ;
//    private String city ;
//    @Column(nullable = false)
//    private String pincode;

    @ManyToMany(
            fetch = FetchType.LAZY
    )
    @JoinTable(
            name = "childrens",
            joinColumns = {@JoinColumn(name = "parent_id")},
            inverseJoinColumns = @JoinColumn( name = "child_id")
    )
    private List<Child> children;

    @OneToMany(mappedBy = "createdBy" , fetch = FetchType.LAZY)
    private List<Orders> orders;


}
