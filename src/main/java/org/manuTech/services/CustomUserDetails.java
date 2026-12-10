package org.manuTech.services;

import java.util.Collections;

import org.manuTech.entity.HT_User;
import org.manuTech.repo.HT_UserRepo;
import org.springframework.security.core.userdetails.User;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.stereotype.Service;

@Service
public class CustomUserDetails implements UserDetailsService {

    private final HT_UserRepo userRepo;

    public CustomUserDetails(HT_UserRepo userRepo) {
        this.userRepo = userRepo;
    }

    @Override
    public UserDetails loadUserByUsername(String username) throws UsernameNotFoundException {
        HT_User user = this.userRepo.findByUsername(username);
        if (user == null) {
            throw new UsernameNotFoundException("User Not Found");
        }
        return new User(user.getUsername(), user.getPassword(), Collections.emptyList());
    }
}