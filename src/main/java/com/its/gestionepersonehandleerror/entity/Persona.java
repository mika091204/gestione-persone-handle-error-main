package com.its.gestionepersonehandleerror.entity;

import jakarta.persistence.*;
import lombok.*;

@Entity
@Table (name = "persone_db")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class Persona {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String nome;
    private String cognome;
    private Integer eta;
    private String email;
    private String indirizzo;
}
