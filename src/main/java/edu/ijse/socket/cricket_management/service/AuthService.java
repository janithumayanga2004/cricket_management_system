package edu.ijse.socket.cricket_management.service;

import edu.ijse.socket.cricket_management.dto.AuthDTO;
import edu.ijse.socket.cricket_management.dto.AuthResponseDTO;
import edu.ijse.socket.cricket_management.dto.RegisterDTO;
import edu.ijse.socket.cricket_management.entity.Role;
import edu.ijse.socket.cricket_management.entity.User;
import edu.ijse.socket.cricket_management.repository.UserRepository;
import edu.ijse.socket.cricket_management.util.JwtUtil;
import lombok.RequiredArgsConstructor;
import org.springframework.security.authentication.BadCredentialsException;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor

public class AuthService {
    private final UserRepository userRepository;
    private final PasswordEncoder passwordEncoder;
    private final JwtUtil jwtUtil;

    public AuthResponseDTO authenticate(AuthDTO authDTO) {
        User user =
                userRepository.findByUsername(authDTO.getUsername())
                        .orElseThrow(
                                () -> new UsernameNotFoundException
                                        ("Username not found"));
        System.out.println(user);
        if (!passwordEncoder.matches(
                authDTO.getPassword(),
                user.getPassword())) {
            throw new BadCredentialsException("Incorrect password");
        }
        String token = jwtUtil.generateToken(authDTO.getUsername());
        String role = String.valueOf(user.getRole());
        System.out.println(user.getRole());
        return new AuthResponseDTO(token, role);
    }

    public String register(RegisterDTO registerDTO) {
        if (userRepository.findByUsername(
                registerDTO.getUsername()).isPresent()) {
            throw new RuntimeException("Username already exists");
        }
        System.out.println("Username : " + registerDTO.getUsername());
        User user = User.builder()
                .username(registerDTO.getUsername())
                .password(passwordEncoder.encode(
                        registerDTO.getPassword()))
                .role(Role.USER)
                .build();
        userRepository.save(user);
        return "User Registration Success";
    }
}
