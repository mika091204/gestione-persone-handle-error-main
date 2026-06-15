package com.its.gestionepersonehandleerror.service.implementation;

import com.its.gestionepersonehandleerror.dto.PersonaDTO;
import com.its.gestionepersonehandleerror.entity.Persona;
import com.its.gestionepersonehandleerror.error.ResourceNotFoundException;
import com.its.gestionepersonehandleerror.mapper.PersonaMapper;
import com.its.gestionepersonehandleerror.repository.PersonaRepository;
import com.its.gestionepersonehandleerror.service.PersonaService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;

@Service
public class PersonaServiceImpl implements PersonaService {

    @Autowired
    PersonaRepository repository;

    PersonaMapper mapper = new PersonaMapper();

    @Override
    public List<PersonaDTO> get(Long id) {
        List<PersonaDTO> personeDTO = new ArrayList<>();
        Persona persona = new Persona();
        PersonaDTO dto = new PersonaDTO();

        if (id==null){
            if(repository.findAll().isEmpty()){
                throw new ResourceNotFoundException("Nessuna persona trovata.");
            } else {
                List<Persona> persone = repository.findAll();
                for (Persona p: persone){
                    dto = mapper.entityToUiDTO(p);
                    personeDTO.add(dto);
                }
            }
        } else {
            if (repository.existsById(id)){
                persona = repository.getReferenceById(id);
                dto = mapper.entityToUiDTO(persona);
                personeDTO.add(dto);
            } else {
                throw new ResourceNotFoundException("Nessuna persona associata all'id " +id+ ".");
            }
        }

        return personeDTO;
    }

    @Override
    public String createUpdate(PersonaDTO dto) {

         if (){
            Long id = dto.getId();
            Persona persona = mapper.DTOtoEntity(dto);

            if (id == null) {
                repository.save(persona);
                return "Persona aggiunta con successo.";
            } else {
                if (repository.existsById(id)) {
                    repository.save(persona);
                    return "Dati sovrascritti con successo.";
                } else {
                    return "Nessuna persona con id " + id + " trovata. Impossibile sovrascrivere.";
                }
            }
        } else {

        }
    }

    @Override
    public String delete(Long id) {
        return "";
    }

    private void validPersonaDTO(PersonaDTO dto){
        if (dto.getNome() == null){
            
        }
    }
}
