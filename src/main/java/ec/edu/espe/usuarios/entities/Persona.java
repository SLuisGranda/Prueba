package ec.edu.espe.usuarios.entities;

import java.util.UUID;

import org.hibernate.annotations.UuidGenerator;

import jakarta.persistence.Column;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.Id;
import jakarta.persistence.MappedSuperclass;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@MappedSuperclass
@AllArgsConstructor
@NoArgsConstructor
@Data
public abstract class Persona {

    @Id
    @GeneratedValue
    @UuidGenerator
    private UUID id;   
    
    @Column(unique = true, length = 10, nullable = false)
    private String identificacion;

    @Column(nullable = false, length = 30 )
    private String nombre;

    @Column(nullable = false, length = 30 )
    private String apellido;

    @Column(unique = true, length = 50, nullable = false)
    private String email;

    @Column(nullable = false, length = 10)
    private String telefono;
}
