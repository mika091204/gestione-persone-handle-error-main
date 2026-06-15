package com.its.gestionepersonehandleerror.controller;

import com.its.gestionepersonehandleerror.dto.PersonaDTO;
import com.its.gestionepersonehandleerror.service.PersonaService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("api/persone")
class PersonaController {

    @Autowired
    PersonaService service;

    @GetMapping
    public List<PersonaDTO> get(@RequestParam (name = "id", required = false) Long id) {
        return service.get(id);
    }

    @PostMapping("/create-update")
    public String createUpdate(@RequestBody PersonaDTO dto) {
        return service.createUpdate(dto);
    }


}
