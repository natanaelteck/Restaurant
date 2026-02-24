package com.urbanbites.model;

import jakarta.persistence.*;
import java.util.List;

@Entity
public class Order {
    @Id @GeneratedValue
    private Long id;

    @OneToMany(cascade=CascadeType.ALL)
    private List<CartItem> items;

    private double total;

    private String username;

    private boolean paid;

    // getters e setters
}
