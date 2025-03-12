package com.nlbd.auth.db.service;

import com.nlbd.auth.db.CustomUserDetails;
import com.nlbd.auth.db.dao.UserDao;
import com.nlbd.auth.db.entity.TblUser;
import lombok.AllArgsConstructor;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.stereotype.Component;

@Component
@AllArgsConstructor
public class CustomUserDetailsService implements UserDetailsService {
    private final UserDao userDao;

    @Override
    public UserDetails loadUserByUsername(String email) throws UsernameNotFoundException {
        TblUser tblUser = userDao.getUserByEmail(email);

        CustomUserDetails customUserDetails = new CustomUserDetails();
        customUserDetails.fromTblUser(tblUser);

        return customUserDetails;
    }
}
