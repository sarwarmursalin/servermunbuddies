package com.nlbd.auth.db;

import com.nlbd.auth.db.entity.TblRole;
import com.nlbd.auth.db.entity.TblUser;
import lombok.AllArgsConstructor;
import org.springframework.security.core.GrantedAuthority;
import org.springframework.security.core.authority.SimpleGrantedAuthority;
import org.springframework.security.core.userdetails.UserDetails;

import java.util.ArrayList;
import java.util.Collection;
import java.util.List;

@AllArgsConstructor
public class CustomUserDetails extends TblUser implements UserDetails {
    @Override
    public Collection<? extends GrantedAuthority> getAuthorities() {
        List<TblRole> roles = getRole();
        ArrayList<SimpleGrantedAuthority> grantedAuthorities = new ArrayList<>(roles.size());
        for(TblRole role : roles){
            grantedAuthorities.add(new SimpleGrantedAuthority(role.getName()));
        }
        return grantedAuthorities;
    }

    @Override
    public String getUsername() {
        return getEmail();
    }

    @Override
    public String getPassword() {
        return super.getPassword();
    }

    @Override
    public boolean isAccountNonExpired() {
        return true;
    }

    @Override
    public boolean isAccountNonLocked() {
        return true;
    }

    @Override
    public boolean isCredentialsNonExpired() {
        return true;
    }

    @Override
    public boolean isEnabled() {
        return this.getEnabled();
    }

    public void fromTblUser(TblUser tblUser){
        setId(tblUser.getId());
        setEmail(tblUser.getEmail());
        setFullName(tblUser.getFullName());
        setNickName(tblUser.getNickName());
        setCellphoneNumber(tblUser.getCellphoneNumber());
        setProfilePicture(tblUser.getProfilePicture());
        setPassword(tblUser.getPassword());
        setEnabled(tblUser.getEnabled());
        setVerification_code(tblUser.getVerification_code());
        setRole(tblUser.getRole());
    }
}