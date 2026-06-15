package com.its.gestionepersonehandleerror.mapper;

import com.its.gestionepersonehandleerror.dto.PersonaDTO;
import com.its.gestionepersonehandleerror.entity.Persona;

public class PersonaMapper {

    public PersonaDTO entityToDTO (Persona p){
        PersonaDTO dto = PersonaDTO.builder()
                .id(p.getId())
                .nome(p.getNome())
                .cognome(p.getCognome())
                .eta(p.getEta())
                .email(p.getEmail())
                .indirizzo(p.getIndirizzo())
                .build();

        return dto;
    }

    public PersonaDTO entityToUiDTO(Persona p){
        PersonaDTO dto = PersonaDTO.builder()
                .nome(p.getNome())
                .cognome(p.getCognome())
                .eta(p.getEta())
                .build();

        return dto;

    }

    public Persona DTOtoEntity(PersonaDTO dto){
        Persona p = Persona.builder()
                .nome(dto.getNome())
                .cognome(dto.getCognome())
                .eta(dto.getEta())
                .email(dto.getEmail())
                .indirizzo(dto.getIndirizzo())
                .build();

        return p;
    }


}
