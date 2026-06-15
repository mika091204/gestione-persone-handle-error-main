package com.its.gestionepersonehandleerror.service;

import com.its.gestionepersonehandleerror.dto.PersonaDTO;

import java.util.List;

public interface PersonaService {
    List<PersonaDTO> get(Long id);
    String createUpdate(PersonaDTO dto);
    String delete(Long id);
}
