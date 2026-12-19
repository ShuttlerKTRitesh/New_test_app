
package com.example.demo.Model;

import org.springframework.security.core.userdetails.User;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

import lombok.RequiredArgsConstructor;

@Service
@RequiredArgsConstructor
public class MyAppUserService implements UserDetailsService {

    private final MyAppUserRepository repository;
    private final PasswordEncoder passwordEncoder;

    // Used during signup
    public MyAppUser registerUser(MyAppUser user) {

        String encodedPassword =
                passwordEncoder.encode(user.getPassword());

        user.setPassword(encodedPassword);

        return repository.save(user);
    }

    // Used during login
    @Override
    public UserDetails loadUserByUsername(String username)
            throws UsernameNotFoundException {

        MyAppUser user = repository.findByUsername(username)
                .orElseThrow(() ->
                    new UsernameNotFoundException("User not found: " + username));

        return User.withUsername(user.getUsername())
                .password(user.getPassword())
                .roles("USER")
                .build();
    }
}