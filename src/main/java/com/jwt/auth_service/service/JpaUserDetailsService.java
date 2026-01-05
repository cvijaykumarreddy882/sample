package com.jwt.auth_service.service;

import com.jwt.auth_service.entity.AppUser;
import com.jwt.auth_service.repository.UserRepository;
import org.springframework.security.core.authority.SimpleGrantedAuthority;
import org.springframework.security.core.userdetails.User;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.stereotype.Service;

@Service
public class JpaUserDetailsService implements UserDetailsService {

    private final UserRepository repo;

    public JpaUserDetailsService(UserRepository repo){
        this.repo=repo;
    }

    @Override
    public UserDetails loadUserByUsername(String username) throws UsernameNotFoundException {

        AppUser user=repo.findByUsername(username)
                .orElseThrow(()->new UsernameNotFoundException("Invalid User Details!!!"));
        var authorities=user.getRoles().stream()
                .map(r-> new SimpleGrantedAuthority(r.getName()))
                .toList();

        return new User(user.getUsername(),user.getPassword(),authorities);
    }
}
