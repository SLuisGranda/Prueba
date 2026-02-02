package ec.edu.espe.usuarios.repository;

import java.util.UUID;

import org.springframework.data.jpa.repository.JpaRepository;

import ec.edu.espe.usuarios.entities.Medico;

public interface MedicoRepository extends JpaRepository<Medico, UUID> {

}
