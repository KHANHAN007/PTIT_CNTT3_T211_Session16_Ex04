package com.ex03.security;

import com.ex03.entity.User;
import com.ex03.repository.UserRepository;
import org.springframework.security.core.GrantedAuthority;
import org.springframework.security.core.authority.SimpleGrantedAuthority;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.core.userdetails.UsernameNotFoundException;

import java.util.List;

public class UserDetailServiceCustom implements UserDetailsService {
    private final UserRepository userRepository;
    public UserDetailServiceCustom(UserRepository userRepository) {
        this.userRepository = userRepository;
    }
    @Override
    public UserDetails loadUserByUsername(String username) throws UsernameNotFoundException{
        User user = userRepository.findByUsername(username)
                .orElseThrow(() -> new UsernameNotFoundException("User not found with username: " + username));

        List<GrantedAuthority> authorityList = List.of(new SimpleGrantedAuthority("ROLE_" + user.getRole()));

        return new UserPrincipal(user, authorityList);
    }
}
