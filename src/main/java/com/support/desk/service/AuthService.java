package com.support.desk.service;

import com.support.desk.dto.JwtResponse;
import com.support.desk.dto.UserRegistrationDTO;
import com.support.desk.enitity.User;
import com.support.desk.jwt.JwtAuthenticationHelper;
import com.support.desk.repository.UserRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.BadCredentialsException;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.stereotype.Service;

@Service
public class AuthService {

    @Autowired
    UserRepository userRepository;

    @Autowired
    UserDetailsService userDetailsService;

    @Autowired
    JwtAuthenticationHelper jwtHelper;

    @Autowired
    AuthenticationManager manager;
    public JwtResponse login(UserRegistrationDTO userDto) {

        //authenticate with Authentication manager
        this.doAuthenticate(userDto.getUsername(),userDto.getPassword());

        UserDetails userDetails = userDetailsService.loadUserByUsername(userDto.getUsername());
        String token = jwtHelper.generateToken(userDetails);
        User user = userRepository.findByUsername(userDto.getUsername())
                .orElseThrow(()-> new UsernameNotFoundException("NOT FOUND"));
        UserRegistrationDTO userDto1=new UserRegistrationDTO();
        userDto1.setFullName(user.getFullName());
        JwtResponse response = JwtResponse.builder().user(userDto1).token(token).build();

        return response;
    }
    private void doAuthenticate(String username, String password) {

        UsernamePasswordAuthenticationToken authenticationToken = new UsernamePasswordAuthenticationToken(username, password);
        try {
            manager.authenticate(authenticationToken);

        }catch (BadCredentialsException e) {
            throw new BadCredentialsException("Invalid Username or Password");
        }
    }

}
