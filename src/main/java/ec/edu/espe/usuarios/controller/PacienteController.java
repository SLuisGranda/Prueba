package ec.edu.espe.usuarios.controller;

import java.util.UUID;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import ec.edu.espe.usuarios.dtos.CreatePacienteDto;
import ec.edu.espe.usuarios.entities.Paciente;
import ec.edu.espe.usuarios.services.PacienteService;
import jakarta.validation.Valid;

@RestController
@RequestMapping("api/pacientes")
public class PacienteController {

    @Autowired
    private PacienteService service;

    @PostMapping("/")
    public Paciente create(@Valid @RequestBody CreatePacienteDto dto) {
    return service.create(dto);
    }
      
    @GetMapping("/{id}")
    public Paciente getById(@PathVariable UUID id) {
        return service.getById(id);
    }

   

}
