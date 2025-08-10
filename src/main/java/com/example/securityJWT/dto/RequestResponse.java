package com.example.securityJWT.dto;


import com.example.securityJWT.entity.Product;
import com.example.securityJWT.entity.User;
import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.fasterxml.jackson.annotation.JsonInclude;
import lombok.Data;

import java.util.List;

@Data
@JsonIgnoreProperties(ignoreUnknown = true) //Deserialize response from the user and convert it into an object and ignores the fields that user did not type in.
@JsonInclude(JsonInclude.Include.NON_NULL) //Serializing (Converting an object into JSON property and ignores those fields that does not have value)
public class RequestResponse {

    private int statusCode;
    private String error;
    private String message;
    private String token;
    private String refreshToken;
    private String expirationTime;
    private String name;
    private String email;
    private String role;
    private String password;
    private List<Product> products;
    private User user;

}
