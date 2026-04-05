package RegistroUsuarios.caso2.Controllers;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import RegistroUsuarios.caso2.Models.UserModel;
import RegistroUsuarios.caso2.Services.UserService;
import jakarta.validation.Valid;




@RestController
@RequestMapping("/api/v1/usuarios")

public class UserController {

    @Autowired
    private UserService userService;

    //GET /api/v1/usuarios
    @GetMapping
    public ResponseEntity<List<UserModel>> getAlls() {
        return ResponseEntity.ok(userService.getAlls());
    }

    //POST /api/v1/usuarios
    @PostMapping
    public ResponseEntity<?> saveProduct(@Valid @RequestBody UserModel user) {
        UserModel saved = userService.saveUser(user);
        return ResponseEntity.status(HttpStatus.CREATED).body(saved);
    }

    //DELETE /api/v1/usuarios/{email}
    @DeleteMapping("/{email}")
    public ResponseEntity<?> deleteUser(@PathVariable String email){
        try {
            if (userService.deleteProductByEmail(email)){
            return ResponseEntity.ok("Usuario "+ email + " eliminado correctamente");
        }
            return ResponseEntity.status(HttpStatus.NOT_FOUND).body("Usuario" + email + " no encontrado"); 
        
        }catch (Exception e) {
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).body("Error al eliminar el usuario: " + e.getMessage());
        }
    }
       
}
