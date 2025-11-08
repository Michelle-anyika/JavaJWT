package org.example.jwts.service;


import org.example.jwts.model.UserPrincipal;
import org.example.jwts.model.Users;
import org.example.jwts.repo.UserRepo;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.stereotype.Service;

@Service
public class MyUserDetailsService implements UserDetailsService {

    @Autowired
    private UserRepo userRepo;

    @Override
    public UserDetails loadUserByUsername(String username) throws UsernameNotFoundException {
        System.out.println("loadUserByUsername called with -> " + username);
        Users user = userRepo.findByUsername(username);
        if (user == null) {
            System.out.println("User Not Found for username: " + username);
            throw new UsernameNotFoundException("user not found");
        }
        return new UserPrincipal(user);
    }
}
