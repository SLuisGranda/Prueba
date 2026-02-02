package ec.edu.espe.usuarios.services;

import java.util.UUID;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import ec.edu.espe.usuarios.dtos.CreatePacienteDto;
import ec.edu.espe.usuarios.entities.Paciente;
import ec.edu.espe.usuarios.repository.PacienteRepository;
import lombok.RequiredArgsConstructor;

@Service
@RequiredArgsConstructor
public class PacienteServiceImpl implements PacienteService {

    @Autowired
    private PacienteRepository repository;

    @Override
    public Paciente create(CreatePacienteDto dto) {
        Paciente paciente = new Paciente();
        paciente.setIdentificacion(dto.getIdentificacion());
        paciente.setNombre(dto.getNombre());
        paciente.setApellido(dto.getApellido());  
        paciente.setEmail(dto.getEmail());
        paciente.setTelefono(dto.getTelefono());
        paciente.setSeguro(dto.getSeguro());
        paciente.setContactoEmergencia(dto.getContactoEmergencia());
        return repository.save(paciente);    
    }

    @Override
    public Paciente getById(UUID id) {
         return repository.findById(id).orElseThrow(
            () -> new IllegalArgumentException("Paciente no encontrado con id: " + id));
    }

    @Override
    public Paciente getByIdentificacion(String identificacion) {
          return null; 
    }

    @Override
    public Paciente getAll() {
        // TODO Auto-generated method stub
        throw new UnsupportedOperationException("Unimplemented method 'getAll'");
    }

    

}
