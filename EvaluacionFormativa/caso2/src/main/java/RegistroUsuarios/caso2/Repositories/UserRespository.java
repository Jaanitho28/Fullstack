package RegistroUsuarios.caso2.Repositories;

import org.springframework.stereotype.Repository;

import RegistroUsuarios.caso2.Models.UserModel;

import java.util.ArrayList;
import java.util.List;

@Repository
public class UserRespository {
    private final List<UserModel> userList = new ArrayList<>();
    private int nextId = 1;

    public UserRespository(){
        userList.add(UserModel.builder()
            .id(nextId++)
            .nombre("Armando Valenzuela")
            .edad(22)
            .correo("arma.vale@duoc.cl")
            .build());

        userList.add(UserModel.builder()
            .id(nextId++)
            .nombre("Moira Parada")
            .edad(22)
            .correo("moira.para@duoc.cl")
            .build());
    }

    public List<UserModel> getAllUser(){
        return userList;
    }

    public UserModel save(UserModel newUser){
        newUser.setId(nextId++);
        userList.add(newUser);
        return newUser;
    }

    public boolean deleteUserByEmail(String correo){
        return userList.removeIf(user -> user.getCorreo().equalsIgnoreCase(correo));
    }

}
