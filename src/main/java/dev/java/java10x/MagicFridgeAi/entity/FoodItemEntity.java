package dev.java.java10x.MagicFridgeAi.entity;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDate;
import java.time.LocalDateTime;

@Entity
@Table(name = "tb_food_item")
@NoArgsConstructor
@AllArgsConstructor
@Data
public class FoodItemEntity {

    @Id
    @Column
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column
    private String nome;

    @Column
    @Enumerated(EnumType.STRING)
    private Categoria categoria;

    @Column
    private Integer quantidade;

    @Column
    private LocalDate validade;

}
