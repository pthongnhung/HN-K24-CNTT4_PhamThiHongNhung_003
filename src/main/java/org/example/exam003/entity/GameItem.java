package org.example.exam003.entity;

import jakarta.persistence.*;
import jakarta.validation.constraints.*;
import lombok.*;

import java.time.LocalDate;

@Entity
@Table(name = "gameitem")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class GameItem {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @NotBlank
    @Size(min = 5, max = 150)
    private String itemName;

    @NotBlank
    private String gameTitle;

    private Double marketPrice;

    @NotNull
    @PastOrPresent
    private LocalDate dropDate;

    private String itemImage;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "rarity_id")
    private Rarity rarity;

    private Boolean isTradeable;
}