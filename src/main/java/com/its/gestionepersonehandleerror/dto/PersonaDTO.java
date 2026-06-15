package com.its.gestionepersonehandleerror.dto;

import lombok.*;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class PersonaDTO {
    private Long id;

    private String nome;
    private String cognome;
    private Integer eta;
    private String email;
    private String indirizzo;

    public PersonaDTO(String nome, String cognome, Integer eta, String email, String indirizzo) {
        this.nome = nome;
        this.cognome = cognome;
        this.eta = eta;
        this.email = email;
        this.indirizzo = indirizzo;
    }

    public PersonaDTO(String nome, String cognome, Integer eta) {
        this.nome = nome;
        this.cognome = cognome;
        this.eta = eta;
    }
}
