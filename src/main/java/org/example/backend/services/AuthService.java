package org.example.backend.services;

import lombok.RequiredArgsConstructor;
import org.example.backend.dtos.AuthResponseDto;
import org.example.backend.dtos.UserLoginDto;
import org.example.backend.dtos.UserRegistrationDto;
import org.example.backend.entities.Role;
import org.example.backend.entities.User;
import org.example.backend.mappers.UserMapper;
import org.example.backend.security.JwtService;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.Authentication;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class AuthService {
    
    private final UserService userService;
    private final JwtService jwtService;
    private final AuthenticationManager authenticationManager;
    private final UserMapper userMapper;
    
    public AuthResponseDto register(UserRegistrationDto registrationDto) {
        User user = userMapper.userRegistrationDtoToUser(registrationDto);
        user.setPassword(registrationDto.getPassword());
        user.setRole(Role.USER);
        
        User savedUser = userService.createUser(user);
        String token = jwtService.generateToken(savedUser);
        
        return new AuthResponseDto(
                token,
                savedUser.getUsername(),
                savedUser.getRole().name(),
                "User registered successfully"
        );
    }
    
    public AuthResponseDto login(UserLoginDto loginDto) {
        Authentication authentication = authenticationManager.authenticate(
                new UsernamePasswordAuthenticationToken(
                        loginDto.getUsername(),
                        loginDto.getPassword()
                )
        );
        
        User user = (User) authentication.getPrincipal();
        String token = jwtService.generateToken(user);
        
        return new AuthResponseDto(
                token,
                user.getUsername(),
                user.getRole().name(),
                "Login successful"
        );
    }
}
