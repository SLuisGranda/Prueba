package ec.edu.espe.usuarios.entities;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.Table;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

 @Entity
 @Table(name = "medico")
 @Data
 @NoArgsConstructor
 @AllArgsConstructor
public class Medico extends Persona {

    @Column(nullable = false, length = 50)
    private String especialidad;

    @Column(nullable=true)
    private int aniosExperiencia;

    @Column(nullable=false, unique=true, length=20 )
    private String registroProfecional;



}
