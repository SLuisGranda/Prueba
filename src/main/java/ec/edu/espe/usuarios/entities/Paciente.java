package ec.edu.espe.usuarios.entities;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.Table;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;


 @Entity
 @Table(name = "paciente")
 @Data
 @NoArgsConstructor
 @AllArgsConstructor
public class Paciente extends Persona {
   

    @Column(length = 50)
    private String seguro;

    @Column(length = 50)
    private String contactoEmergencia;
}
