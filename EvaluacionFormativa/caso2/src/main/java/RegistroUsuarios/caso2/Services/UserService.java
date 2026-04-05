package RegistroUsuarios.caso2.Services;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import RegistroUsuarios.caso2.Models.UserModel;
import RegistroUsuarios.caso2.Repositories.UserRespository;

@Service
public class UserService {

    @Autowired
    private UserRespository userRespository;


    public List<UserModel> getAlls(){
        try {
            return userRespository.getAllUser();
        } catch (Exception e) {
            throw new RuntimeException("Error al obtener todos los usuarios: "+ e.getMessage());
        }
    }
     
    public UserModel saveUser(UserModel user){
        try {
            return userRespository.save(user);
        } catch (Exception e) {
            throw new RuntimeException("Error al guardar el usuario: "+ e.getMessage());
        }
    }

    public boolean deleteProductByEmail(String email){
        try {
            return userRespository.deleteUserByEmail(email);
        } catch (Exception e) {
            throw new RuntimeException("Error al eliminar el usuario: "+ e.getMessage());
        }
    }
}
