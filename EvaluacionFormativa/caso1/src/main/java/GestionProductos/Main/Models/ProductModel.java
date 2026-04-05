package GestionProductos.Main.Models;

import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotBlank;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor
@Builder
public class ProductModel {
   
    private int id;

    @Min(value = 1, message = "El precio debe ser mayor a 1.")
    private int precio;

    @NotBlank(message = "Se debe ingresar un nombre.")
    private String nombre;

    @NotBlank(message = "Se debe ingresar una categoria.")
    private String categoria;

}
