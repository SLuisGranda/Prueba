package ec.edu.espe.usuarios.services;

import java.util.UUID;

import ec.edu.espe.usuarios.dtos.CreateMedicoDto;
import ec.edu.espe.usuarios.entities.Medico;

public interface MedicoService {

    Medico create(CreateMedicoDto dto);

    Medico getById(UUID id);
}
