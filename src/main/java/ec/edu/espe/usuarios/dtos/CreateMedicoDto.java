package ec.edu.espe.usuarios.dtos;

import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.Max;
import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class CreateMedicoDto {


    
    @NotNull
    @Size(max = 10 )
    private String identificacion;
    
    @NotBlank
    @Size(min=1, max = 30)
    private String nombre;

    @NotBlank
    @Size(min=1, max = 30)
    private String apellido;

    @NotBlank
    @Size(min=1, max = 30)
    @Email
    private String email;

    @NotBlank
    @NotNull
    @Size(max=10)
    private String telefono;

    @NotBlank
    @NotNull
    @Size(min= 10, max=50)
    private String especialidad;

    @NotBlank
    @NotNull
    @Size(min= 10, max=50)
    private String registroProfecional;

    @NotBlank
    @Min(value= 0) 
    @Max(value= 30)    
    private int aniosExperiencia;

}
