package com.gestaocursos1.gestaodecursosapplication.modules.users.UseCases;

import com.gestaocursos1.gestaodecursosapplication.modules.users.DTOs.UserDTO;
import com.gestaocursos1.gestaodecursosapplication.modules.users.Models.Users;
import com.gestaocursos1.gestaodecursosapplication.modules.users.exceptions.ValidationException;
import com.gestaocursos1.gestaodecursosapplication.modules.users.repository.UserRepository;
import com.gestaocursos1.gestaodecursosapplication.modules.utils.EmailValidator;
import com.gestaocursos1.gestaodecursosapplication.modules.utils.PasswordValidator;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

@Service
public class CreateUserUseCase {
    private static final String EMAIL_PATTERN ="^[A-Za-z0-9+_.-]+@[A-Za-z0-9.-]+$";



    @Autowired
    private PasswordEncoder passwordEncoder;


    @Autowired
    UserRepository userRepository;



    public static String getEmailPattern() {
        return EMAIL_PATTERN;
    }

    public Users execute(UserDTO userDTO) throws ValidationException {

        var passwordCrypt = passwordEncoder.encode(userDTO.getPassword());

        Users.builder()
                .id(userDTO.getId())
                .role(userDTO.getRole())
                .email(userDTO.getEmail())
                .name(userDTO.getName())
                .password(passwordCrypt)
                .build();


        //Dados obrigatórios
        if (userDTO.getEmail() == null
        && userDTO.getName()==null
        && userDTO.getPassword()==null
        && userDTO.getRole()==null)
        {
            throw new ValidationException("Todos dados obrigatórios devem ser preenchidos");
        }
        if (!EmailValidator.isvalid(userDTO.getEmail())){
            throw new ValidationException("Email inválido");
        }

        if(!PasswordValidator.isPasswordSecure(userDTO.getPassword())){
            throw new ValidationException("Senha inválida");
        }

        //verificar se e-mail está cadastrado
        var users = userRepository.findByEmail(userDTO.getEmail());
        if (users.isPresent()){
            throw new ValidationException("email ja cadastrado");
        }
        var user=Users.builder()
                .role(userDTO.getRole())
                .id(userDTO.getId())
                .email(userDTO.getEmail())
                .name(userDTO.getName())
                .password(passwordCrypt)
                .build();

        if (user.getRole()==null){
            throw new ValidationException("Deve ser passado o tipo do usuário");
        }


        var result = userRepository.save(user);

       return result;
    }


}



