package com.example.demo.Config;

import com.example.demo.Model.User;
import org.springframework.security.core.GrantedAuthority;
import org.springframework.security.core.authority.SimpleGrantedAuthority;
import org.springframework.security.core.userdetails.UserDetails;

import java.util.Collections;
import java.util.Collection;

public class UserPrincipal implements UserDetails {

    // 1. Khai báo 2 thuộc tính đúng theo yêu cầu bài tập
    private final User user;
    private final Collection<? extends GrantedAuthority> authorities;

    // contructor
    public UserPrincipal(User user, Collection<? extends GrantedAuthority> authorities) {
        this.user = user;
        this.authorities = authorities;
    }

    // contructor rut gon
    public UserPrincipal(User user) {
        this.user = user;
        String roleName = user.getRole().startsWith("ROLE") ? user.getRole() : "ROLE_" + user.getRole();
        this.authorities = Collections.singletonList(new SimpleGrantedAuthority(roleName));
    }

    // getter cho doi tuong user goc neu can dung chung ve sau
    public User getUser() {
        return user;
    }

    // Thuwcj thi cac phuong thuc bat buoc cua userDetails
    @Override
    public Collection<? extends GrantedAuthority> getAuthorities() {
        return authorities;
    }
    @Override
    public String getPassword() {
        return user.getPassword();
    }
    @Override
    public String getUsername() {
        return user.getUsername();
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
        return user.isEnabled();
    }
}
