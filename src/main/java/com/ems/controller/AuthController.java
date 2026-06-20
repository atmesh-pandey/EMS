package com.ems.controller;

import com.ems.dto.APIResponse;
import com.ems.dto.LoginDto;
import com.ems.dto.UserDto;
import com.ems.service.AuthService;
import com.ems.service.JwtService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.HttpStatusCode;
import org.springframework.http.ResponseEntity;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.Authentication;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/v1/auth")
public class AuthController {

    @Autowired
    private AuthService authService;

    @Autowired
    private JwtService jwtService;

    @Autowired
    private AuthenticationManager authManager;

    @PostMapping("/register")
    public ResponseEntity<APIResponse<String>> register(@RequestBody UserDto dto) {
        APIResponse<String> response = authService.register(dto);
        return new ResponseEntity<>(response, HttpStatusCode.valueOf(response.getStatus()));
    }

    @PostMapping("/login")
    public ResponseEntity<APIResponse<String>> loginCheck(@RequestBody LoginDto loginDto){

        UsernamePasswordAuthenticationToken token =
                new UsernamePasswordAuthenticationToken(
                        loginDto.getUsername(),
                        loginDto.getPassword()
                );

        try {
            Authentication authenticate = authManager.authenticate(token);

            if(authenticate.isAuthenticated()){

                String jwtToken = jwtService.generateToken(loginDto.getUsername());

                APIResponse<String> response = new APIResponse<>();
                response.setMessage("Login Successful");
                response.setStatus(200);
                response.setData(jwtToken);

                return new ResponseEntity<>(response, HttpStatusCode.valueOf(response.getStatus()));

            }

        } catch (Exception e) {
            e.printStackTrace();
        }

        APIResponse<String> response = new APIResponse<>();
        response.setMessage("Login Failed");
        response.setStatus(401);
        response.setData("Invalid username or password");

        return new ResponseEntity<>(response, HttpStatusCode.valueOf(response.getStatus()));
    }
}
