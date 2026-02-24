package com.urbanbites.controller;

import com.urbanbites.model.User;
import com.urbanbites.repository.UserRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/auth")
public class AuthController {

    @Autowired
    private UserRepository userRepo;

    @PostMapping("/register")
    public String register(@RequestBody User user){
        userRepo.save(user);
        return "Usuário registrado!";
    }

    @PostMapping("/login")
    public String login(@RequestBody User user){
        User u = userRepo.findByUsername(user.getUsername());
        if(u != null && u.getPassword().equals(user.getPassword())){
            return "Login bem-sucedido!";
        }
        return "Usuário ou senha incorretos!";
    }
}
