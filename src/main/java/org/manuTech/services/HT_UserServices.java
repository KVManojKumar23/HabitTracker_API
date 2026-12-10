package org.manuTech.services;

import org.manuTech.dto.Response;
import org.manuTech.dto.HT_UserDTO;
import org.manuTech.entity.HT_User;
import org.manuTech.repo.HT_UserRepo;
import org.manuTech.services.IServices.IHT_UserServices;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.AuthenticationException;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

@Service
public class HT_UserServices implements IHT_UserServices {

    private final HT_UserRepo userRepo;
    private final PasswordEncoder passwordEncoder;
    private final AuthenticationManager authenticationManager;
    private final JwtService jwtService;

    public HT_UserServices(HT_UserRepo userRepo, PasswordEncoder passwordEncoder,
            AuthenticationManager authenticationManager, JwtService jwtService) {
        this.userRepo = userRepo;
        this.passwordEncoder = passwordEncoder;
        this.authenticationManager = authenticationManager;
        this.jwtService = jwtService;
    }

    @Override
    public Response register(HT_UserDTO userDTO) {
        boolean existingUser = this.userRepo.existsByUsername(userDTO.getUsername());
        if (existingUser) {
            return Response.builder()
                    .error(true)
                    .message("Username already exists")
                    .build();
        } else {
            HT_User user = new HT_User();
            user.setUsername(userDTO.getUsername());
            user.setPassword(passwordEncoder.encode(userDTO.getPassword()));
            this.userRepo.save(user);
            return Response.builder()
                    .success(true)
                    .message("User registered successfully")
                    .build();
        }
    }

    @Override
    public Response login(HT_UserDTO userDTO) {
        Authentication authentication;
        try {
            authentication = authenticationManager.authenticate(
                    new UsernamePasswordAuthenticationToken(userDTO.getUsername(), userDTO.getPassword()));
        } catch (AuthenticationException e) {
            return Response.builder()
                    .error(true)
                    .message("Invalid username or password")
                    .build();
        }

        UserDetails userDetails = (UserDetails) authentication.getPrincipal();
        String jwt = jwtService.generateToken(userDetails);

        return Response.builder()
                .success(true)
                .message("Login successful")
                .data(jwt)
                .build();
    }

    @Override
    public Response updateUser(HT_UserDTO userDTO) {
        HT_User user = this.userRepo.findByUsername(userDTO.getUsername());
        if (user == null) {
            return Response.builder()
                    .error(true)
                    .message("User not found")
                    .build();
        }
        user.setPassword(userDTO.getPassword());
        this.userRepo.save(user);
        return Response.builder()
                .success(true)
                .message("User updated successfully")
                .build();
    }

    @Override
    public Response deleteUser(Integer id) {
        HT_User user = this.userRepo.findById(id).orElse(null);
        if (user == null) {
            return Response.builder()
                    .error(true)
                    .message("User not found")
                    .build();
        }
        this.userRepo.deleteById(id);
        return Response.builder()
                .success(true)
                .message("User deleted successfully")
                .build();
    }

}
