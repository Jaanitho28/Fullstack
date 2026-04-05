package RegistroUsuarios.caso2.Models;

import jakarta.validation.constraints.NotBlank;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor
@Builder
public class UserModel {

    private int id;

    @NotBlank(message = "Se debe ingresar un nombre.")
    private String nombre;

    @NotBlank(message= "Se debe ingresar una edad.")
    private int edad;

    @NotBlank(message = "Se debe ingresar un correo.")
    private String correo;


}
