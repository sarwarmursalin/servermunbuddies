package com.nlbd.auth.db.dao;

import com.nlbd.auth.db.entity.TblUser;
import com.nlbd.auth.db.repository.TblUserRepository;
import lombok.AllArgsConstructor;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.stereotype.Component;

import java.util.List;

@Component
@AllArgsConstructor
public class UserDao {
    private final TblUserRepository userRepository;

    public TblUser getUserByEmail(String email) throws UsernameNotFoundException {
        List<TblUser> userList = userRepository.findByEmail(email);
        if(userList.isEmpty()){
            throw new UsernameNotFoundException("Could not find user with email " + email);
        }
        else if(userList.size() > 1){
            throw new UsernameNotFoundException("Multiple user found with email " + email);
        }
        else{
            return userList.get(0);
        }
    }
}
