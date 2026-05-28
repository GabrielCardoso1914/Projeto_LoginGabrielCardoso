package com.controledeclientes.entity;

import jakarta.persistence.*;
import lombok.*;

@Entity
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class Estoque {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id_estoque;

    private String localizacao;

    private Integer quantidade;

    @ManyToOne
    @JoinColumn(name = "id_produtos")
    private Produtos produtos;
}