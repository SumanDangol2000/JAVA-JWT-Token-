package com.example.securityJWT.service;

import com.example.securityJWT.dto.RequestResponse;
import com.example.securityJWT.entity.User;
import com.example.securityJWT.repository.UserRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

import java.util.HashMap;

@Service
@RequiredArgsConstructor
public class AuthenticationService {

    private final UserRepository userRepository;
    private final JWTUtils jwtUtils;
    private final PasswordEncoder passwordEncoder;
    private final AuthenticationManager authenticationManager;

    public RequestResponse signUp( RequestResponse registrationRequest){
        RequestResponse response = new RequestResponse();
        try {
            User user = new User();
            user.setEmail(registrationRequest.getEmail());
            user.setPassword(passwordEncoder.encode(registrationRequest.getPassword()));
            user.setRole(registrationRequest.getRole());
            User userResult = userRepository.save(user);
            if(userResult.getId() > 0){
                response.setUser(userResult);
                response.setMessage("User Saved Successfully");
                response.setStatusCode(200);
            }
        }catch (Exception e){
            response.setError(e.getMessage());
            response.setStatusCode(500);

        }
        return  response;
    }

    public RequestResponse signIn(RequestResponse signinRequest){
        RequestResponse response = new RequestResponse();
        try{
            authenticationManager.authenticate(new UsernamePasswordAuthenticationToken(signinRequest.getEmail(), signinRequest.getPassword()));
            var user = userRepository.findByEmail(signinRequest.getEmail()).orElseThrow(()-> new UsernameNotFoundException("User does not exist."));
            System.out.println("User is "+ user);
            var jwt = jwtUtils.generateToken(user);
            var refreshToken = jwtUtils.generateRefreshToken(new HashMap<>(), user);
            response.setStatusCode(200);
            response.setToken(jwt);
            response.setRefreshToken(refreshToken);
            response.setExpirationTime("24Hr");
            response.setMessage("successfully Signed In");
        }catch (Exception e){
            response.setStatusCode(500);
            response.setMessage(e.getMessage());
        }
        return response;
    }

    public  RequestResponse refreshToken(RequestResponse refreshTokenRequest){
        RequestResponse response = new RequestResponse();
        String email = jwtUtils.extractUsername(refreshTokenRequest.getToken());
        User user = userRepository.findByEmail(email).orElseThrow(()-> new UsernameNotFoundException("User does not exist."));
        if(jwtUtils.isTokenValid(refreshTokenRequest.getToken(), user)){
            var jwt = jwtUtils.generateToken(user);
            response.setStatusCode(200);
            response.setToken(jwt);
            response.setRefreshToken(refreshTokenRequest.getToken());
            response.setExpirationTime("24Hr");
            response.setMessage("successfully Refreshed Token");
        }else {
            response.setStatusCode(500);
            response.setMessage("Token is Expired or Invalid");
        }
        return response;
    }


}
