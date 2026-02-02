package ec.edu.espe.usuarios.repository;

import java.util.UUID;

import org.springframework.data.jpa.repository.JpaRepository;

import ec.edu.espe.usuarios.entities.Paciente;

public interface PacienteRepository extends JpaRepository<Paciente, UUID> {

}
