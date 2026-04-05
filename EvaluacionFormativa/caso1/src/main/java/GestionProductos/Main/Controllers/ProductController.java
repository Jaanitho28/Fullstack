package GestionProductos.Main.Controllers;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import GestionProductos.Main.Models.ProductModel;
import GestionProductos.Main.Services.ProductService;

import jakarta.validation.Valid;

@RestController
@RequestMapping("/api/v1/productos")

public class ProductController {

    @Autowired
    private ProductService productService;

    // GET /api/v1/productos
    @GetMapping
    public ResponseEntity<List<ProductModel>> getAlls() {
        return ResponseEntity.ok(productService.getAlls());
    }

    // POST /api/v1/productos
    @PostMapping
    public ResponseEntity<?> saveProduct(@Valid @RequestBody ProductModel product) {
        ProductModel saved = productService.saveProduct(product);
        return ResponseEntity.status(HttpStatus.CREATED).body(saved);
    }

    // DELETE /api/v1/productos/{nombre}
    @DeleteMapping("/{nombre}")
    public ResponseEntity<?> deleteProduct(@PathVariable String nombre) {
        try{
            if (productService.deleteProductByName(nombre)) {
            return ResponseEntity.ok("Producto '" + nombre + "' eliminado correctamente");
        }
            return ResponseEntity.status(HttpStatus.NOT_FOUND)
                                 .body("Producto '" + nombre + "' no encontrado");
        }catch (Exception e){
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).body("Error al eliminar producto: "+ e.getMessage());
        }

    }
}
