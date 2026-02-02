package ec.edu.espe.usuarios.services;

import java.util.UUID;

import ec.edu.espe.usuarios.dtos.CreatePacienteDto;
import ec.edu.espe.usuarios.entities.Paciente;

public interface PacienteService {

    Paciente create(CreatePacienteDto dto);

    Paciente getAll();

    Paciente getById(UUID id);

    Paciente getByIdentificacion(String identificacion);
}
