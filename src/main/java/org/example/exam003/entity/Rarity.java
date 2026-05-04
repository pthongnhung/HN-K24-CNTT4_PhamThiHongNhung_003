package org.example.exam003.entity;

import jakarta.persistence.*;
import lombok.*;

import java.util.List;

@Entity
@Table(name = "rarity")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class Rarity {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String name;

    private Double dropRate;

    @OneToMany(mappedBy = "rarity", cascade = CascadeType.ALL)
    private List<GameItem> items;
}