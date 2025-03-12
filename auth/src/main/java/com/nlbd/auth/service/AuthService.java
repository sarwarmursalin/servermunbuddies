package com.nlbd.auth.service;

import com.nlbd.auth.db.entity.TblUser;
import com.nlbd.auth.db.repository.TblUserRepository;
import io.jsonwebtoken.ExpiredJwtException;
import io.jsonwebtoken.SignatureException;
import jakarta.mail.MessagingException;
import jakarta.mail.internet.MimeMessage;
import lombok.AllArgsConstructor;
import org.springframework.dao.DataIntegrityViolationException;
import org.springframework.mail.javamail.JavaMailSender;
import org.springframework.mail.javamail.MimeMessageHelper;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

import java.io.UnsupportedEncodingException;
import java.util.List;

@Service
@AllArgsConstructor
public class AuthService {
    private final TblUserRepository userRepository;
    private final PasswordEncoder passwordEncoder;
    private final JWTService jwtService;
    private JavaMailSender mailSender;

    public TblUser getUserWithEmail(String email){
        List<TblUser> userList = userRepository.findByEmail(email);
        if(userList.size() == 0){
            throw new RuntimeException("Could not find user with email = " + email);
        }
        else if(userList.size() > 1){
            throw new RuntimeException("Found more than one user with email = " + email);
        }
        else {
            return userList.get(0);
        }
    }

    public boolean saveUser(TblUser user) throws DataIntegrityViolationException {
        user.setPassword(passwordEncoder.encode(user.getPassword()));
        userRepository.save(user);

        return true;
    }

    public String generateToken(TblUser user){
        return jwtService.generateToken(user);
    }

    public boolean validateToken(String token) throws SignatureException, ExpiredJwtException  {
        return jwtService.isTokenValid(token);
    }

    public void sendVerificationEmail(TblUser user, String siteURL)
            throws MessagingException, UnsupportedEncodingException {
        String toAddress = user.getEmail();
        String fromAddress = "noreply@bondsoftltd.com";
        String senderName = "BondSoftLtd";
        String subject = "Please verify your registration";
        String content = "Dear [[name]],<br>"
                + "Please click the link below to verify your registration:<br>"
                + "<h3><a href=\"[[URL]]\" target=\"_self\">VERIFY</a></h3>"
                + "Thank you,<br>"
                + "Bond Sonft Ltd.";

        MimeMessage message = mailSender.createMimeMessage();
        MimeMessageHelper helper = new MimeMessageHelper(message);

        helper.setFrom(fromAddress, senderName);
        helper.setTo(toAddress);
        helper.setSubject(subject);

        content = content.replace("[[name]]", user.getFullName());
        String verifyURL = siteURL + "/api/verify?code=" + user.getVerification_code();

        content = content.replace("[[URL]]", verifyURL);

        helper.setText(content, true);

        mailSender.send(message);
    }

    public boolean verify(String verificationCode) {
        TblUser user = userRepository.findByVerificationCode(verificationCode);

        if (user == null || user.getEnabled()) {
            return false;
        } else {
            user.setVerification_code(null);
            user.setEnabled(true);
            userRepository.save(user);

            return true;
        }
    }

    public void sendForgotPasswordEmail(TblUser user, String siteURL)
            throws MessagingException, UnsupportedEncodingException {
        String toAddress = user.getEmail();
        String fromAddress = "noreply@bondsoftltd.com";
        String senderName = "BondSoftLtd";
        String subject = "Please verify your registration";
        String content = "Dear [[name]],<br>"
                + "Please click the link below to verify your registration:<br>"
                + "<h3><a href=\"[[URL]]\" target=\"_self\">VERIFY</a></h3>"
                + "Thank you,<br>"
                + "Bond Sonft Ltd.";

        MimeMessage message = mailSender.createMimeMessage();
        MimeMessageHelper helper = new MimeMessageHelper(message);

        helper.setFrom(fromAddress, senderName);
        helper.setTo(toAddress);
        helper.setSubject(subject);

        content = content.replace("[[name]]", user.getFullName());
        String verifyURL = siteURL + "/api/forgotVerify?code=" + user.getVerification_code();

        content = content.replace("[[URL]]", verifyURL);

        helper.setText(content, true);

        mailSender.send(message);
    }
}
