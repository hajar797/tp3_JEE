package com.hajar.products_app.entities;

import jakarta.persistence.*;
import jakarta.validation.constraints.*;
import lombok.*;

@Entity
@Data @NoArgsConstructor @AllArgsConstructor
public class Product {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @NotEmpty(message = "Nom obligatoire")
    private String name;

    @Min(value = 1, message = "Prix invalide")
    private double price;

    private int quantity;
}