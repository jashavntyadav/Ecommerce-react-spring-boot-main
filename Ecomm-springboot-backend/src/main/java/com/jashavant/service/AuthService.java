package com.jashavant.service;

import com.jashavant.exception.SellerException;
import com.jashavant.exception.UserException;
import com.jashavant.request.LoginRequest;
import com.jashavant.request.SignupRequest;
import com.jashavant.response.AuthResponse;
import jakarta.mail.MessagingException;

public interface AuthService {

    void sentLoginOtp(String email) throws UserException, MessagingException;
    String createUser(SignupRequest req) throws SellerException;
    AuthResponse signin(LoginRequest req) throws SellerException;

}
