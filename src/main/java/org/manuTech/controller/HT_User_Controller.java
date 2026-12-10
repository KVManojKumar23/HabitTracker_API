package org.manuTech.controller;

import org.manuTech.dto.HT_UserDTO;
import org.manuTech.dto.Response;
import org.manuTech.services.HT_UserServices;
import org.springframework.http.HttpStatus;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController 
@RequestMapping ("/auth")
public class HT_User_Controller {

    private HT_UserServices userServices;

    public HT_User_Controller(HT_UserServices userServices) {
        this.userServices = userServices;
    }

    @GetMapping ("/test")
    public ResponseEntity<Response> test() {
        Response response = new Response();
        response.setSuccess(true);
        response.setMessage("Hello World!");
        return ResponseEntity.status(HttpStatus.OK).body(response);
    }

    @PostMapping ("/register")
    public ResponseEntity<Response> register(@RequestBody HT_UserDTO userDTO) {
        Response response = this.userServices.register(userDTO);
        return ResponseEntity.status(HttpStatus.OK).body(response);
    }

    @PostMapping ("/login")
    public ResponseEntity<Response> login(@RequestBody HT_UserDTO userDTO) {
        Response response = this.userServices.login(userDTO);
        return ResponseEntity.status(HttpStatus.OK).body(response);
    }

}
