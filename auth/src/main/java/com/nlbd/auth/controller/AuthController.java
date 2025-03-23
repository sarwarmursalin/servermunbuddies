package com.nlbd.auth.controller;

import com.nlbd.auth.db.entity.TblUser;
import com.nlbd.auth.dto.request.ForgotPasswordRequest;
import com.nlbd.auth.dto.request.LoginRequest;
import com.nlbd.auth.dto.request.RegisterRequest;
import com.nlbd.auth.dto.request.ValidateTokenRequest;
import com.nlbd.auth.dto.response.*;
import com.nlbd.auth.service.AuthService;
import io.jsonwebtoken.ExpiredJwtException;
import io.jsonwebtoken.SignatureException;
import jakarta.mail.MessagingException;
import jakarta.servlet.http.HttpServletRequest;
import lombok.AllArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import net.bytebuddy.utility.RandomString;
import org.springframework.dao.DataIntegrityViolationException;
import org.springframework.data.repository.query.Param;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.BadCredentialsException;
import org.springframework.security.authentication.DisabledException;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.Authentication;
import org.springframework.web.bind.annotation.*;

import java.io.UnsupportedEncodingException;

@RestController
@AllArgsConstructor
@Slf4j
public class AuthController implements ResponseStatusCode {
    private final AuthService authService;
    private final AuthenticationManager authenticationManager;

    @GetMapping("/getUser")
    public Response getUser(@RequestParam String email){
        try {
            TblUser tblUser = authService.getUserWithEmail(email);
            tblUser.setPassword(null);

            return GetUserResponse.builder()
                    .status(Response.STATUS.OK)
                    .statusCode(200)
                    .message("Found the user")
                    .user(tblUser)
                    .build();
        }
        catch (Exception e){
            return Response.error("Could not find the user with email " + email);
        }
    }

    private String getSiteURL(HttpServletRequest request) {
        String siteURL = request.getRequestURL().toString();
        siteURL = siteURL.replace(request.getServletPath(), "");
        siteURL = siteURL.replace("localhost", "194.233.65.114");
        return siteURL.replace("9090", "1012");
    }

    @PostMapping("/register")
    public Response register(@RequestBody RegisterRequest registerRequestObj, HttpServletRequest httpServletRequest){
        log.info("register called with registerRequestObj = " + registerRequestObj);
        TblUser user = TblUser.builder()
                .email(registerRequestObj.getUserName())
                .password(registerRequestObj.getPassword())
                .cellphoneNumber(registerRequestObj.getCellphoneNumber())
                .fullName(registerRequestObj.getFullName())
                .nickName(registerRequestObj.getNickName())
                .verification_code(RandomString.make(64))
                .enabled(false)
                .build();
        try {
            boolean isAdded = authService.saveUser(user);

            authService.sendVerificationEmail(user, getSiteURL(httpServletRequest));

            if (isAdded) {
                log.info("user added to the system");
                return RegisterResponseObj.builder()
                        .statusCode(Response.SC_OK)
                        .message("User added as inactive. Please go to your email and verify")
                        .build();
            } else {
                log.info("could not add user to the system");
                return RegisterResponseObj.builder()
                        .statusCode(Response.SC_INTERNAL_SERVER_ERROR)
                        .message("could not add user to the system")
                        .build();
            }
        }
        catch (DataIntegrityViolationException e){
            log.error("exception = " + e);
            String message = e.getCause().getCause().getMessage();
            if(message.contains("Duplicate entry") && message.contains("for key")){
                message = "User already exists with email " + registerRequestObj.getUserName()
                        + " or cellphone number " + registerRequestObj.getCellphoneNumber();
            }
            return Response.error(message, DUPLICATE_ENTRY);
        } catch (MessagingException | UnsupportedEncodingException e) {
            throw new RuntimeException(e);
        }
    }

    @PostMapping("/forgotPassword")
    public Response forgotPassword(@RequestBody ForgotPasswordRequest forgotPasswordRequestObj, HttpServletRequest httpServletRequest){
        log.info("register called with forgotPasswordRequestObj = " + forgotPasswordRequestObj);
        try {

            TblUser user = authService.getUserWithEmail(forgotPasswordRequestObj.getUserName());

            if(user == null){
                return RegisterResponseObj.builder()
                        .statusCode(Response.SC_INTERNAL_SERVER_ERROR)
                        .message("Could not find user with email " + forgotPasswordRequestObj.getUserName())
                        .build();
            }

            authService.sendForgotPasswordEmail(user, getSiteURL(httpServletRequest));

            return RegisterResponseObj.builder()
                    .statusCode(Response.SC_OK)
                    .message("Password reset link sent to your email. Please reset your password from your email")
                    .build();
        }
        catch (Exception e) {
            throw new RuntimeException(e);
        }
    }

    @GetMapping("/verify")
    public Response verifyUser(@Param("code") String code) {
        if (authService.verify(code)) {
            return Response.ok("Verify successful");
        } else {
            return Response.ok("Could not verify");
        }
    }

    @PostMapping("/login")
    public Response login(@RequestBody LoginRequest loginRequestObj){
        try {
            Authentication authentication = authenticationManager.authenticate(new UsernamePasswordAuthenticationToken(
                    loginRequestObj.getUserName(), loginRequestObj.getPassword()));

            if(authentication.isAuthenticated()) {
                return LoginResponseObj.builder()
                        .token(authService.generateToken(TblUser.builder()
                                .email(loginRequestObj.getUserName())
                                .cellphoneNumber(loginRequestObj.getCellphoneNumber())
                                .build()))
                        .statusCode(Response.SC_OK)
                        .message("Login successful with generated token")
                        .build();
            }
            else{
                return LoginResponseObj.builder()
                        .token(null)
                        .statusCode(TOKEN_REQUESTED_BY_INVALID_USER)
                        .message("Invalid user credential for login")
                        .build();
            }
        }
        catch (BadCredentialsException be){
            return Response.error(be.getMessage() + ". Please use correct email and password", BAD_CREDENTIAL);
        }
        catch (DisabledException de){
            return Response.error(de.getMessage() + ". Please verify from your email " + loginRequestObj.getUserName(), USER_DISABLED);
        }
    }

    @PostMapping("/validateToken")
    public ValidateTokenResponseObj validateToken(@RequestBody ValidateTokenRequest validateTokenRequestObj){
        try {
            boolean isTokenValid = authService.validateToken(validateTokenRequestObj.getToken());
            return ValidateTokenResponseObj.builder()
                    .isTokenValid(isTokenValid)
                    .statusCode(Response.SC_OK)
                    .message(isTokenValid ? "Token is valid" : "Token is not valid")
                    .build();
        }
        catch (SignatureException e){
            return ValidateTokenResponseObj.builder()
                    .isTokenValid(false)
                    .statusCode(TOKEN_INVALID)
                    .message("Token is not valid")
                    .build();
        }
        catch (ExpiredJwtException e){
            return ValidateTokenResponseObj.builder()
                    .isTokenValid(false)
                    .statusCode(TOKEN_EXPIRED)
                    .message("Token is expired")
                    .build();
        }
    }
}
