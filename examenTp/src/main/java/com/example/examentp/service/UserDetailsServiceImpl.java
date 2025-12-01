package com.example.examentp.service;

import org.springframework.security.core.userdetails.User;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

import java.util.HashMap;
import java.util.Map;
@Service
public class UserDetailsServiceImpl implements UserDetailsService {

    private final Map<String, UserDetails> users = new HashMap<>();
    public UserDetailsServiceImpl(){
        PasswordEncoder encoder = new BCryptPasswordEncoder();
//Ajouter un user de  role USER et un autre de role ADMIN
        users.put("user", User.builder()
                .username("user")
                .password(encoder.encode("1234"))
                .roles("USER")
                .build());

        users.put("admin", User.builder()
                .username("admin")
                .password(encoder.encode("1122"))
                .roles("ADMIN")
                .build());
    }
    @Override
    public UserDetails loadUserByUsername(String username)
            throws UsernameNotFoundException {

    //retun l'objet User en entrant son username
        UserDetails user = users.get(username);
        if(user == null){
            throw new UsernameNotFoundException(username);
        }
        return user;
    }


    }




