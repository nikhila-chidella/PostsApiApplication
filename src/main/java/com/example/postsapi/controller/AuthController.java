package com.example.postsapi.controller;

import com.example.postsapi.model.User;
import com.example.postsapi.repository.UserRepository;
import com.example.postsapi.util.JwtUtil;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.Map;

@RestController
@RequestMapping("/auth")
public class AuthController {

    @Autowired
    private UserRepository userRepository;

    @Autowired
    private AuthenticationManager authenticationManager;

    @Autowired
    private JwtUtil jwtUtil;

    @PostMapping("/login")
    public Map<String, String> login(@RequestBody User user){
//        User dbUser = userRepository.findByUsername(user.getUsername())
//                .orElseThrow(() -> new RuntimeException("User not found"));
//
//        if(!dbUser.getPassword().equals(user.getPassword())){
//            throw new RuntimeException("Invalid password");
//        } -- previous process before password hashing

//        authenticationManager.authenticate(
//                new UsernamePasswordAuthenticationToken(
//                        user.getUsername(),
//                        user.getPassword()
//                )
//        );

        String accessToken = jwtUtil.generateAccessToken(user.getUsername());
        String refreshToken = jwtUtil.refreshToken(user.getUsername());
        return Map.of("accessToken", accessToken,
                      "refreshToken", refreshToken
        );
    }

    @PostMapping("/refresh")
    public Map<String, String> refresh(@RequestBody Map<String, String> req) {

        String refreshToken = req.get("refreshToken");

        String username = jwtUtil.extractUsername(refreshToken);

        if (jwtUtil.validateToken(refreshToken, username)) {
            String newAccessToken = jwtUtil.generateAccessToken(username);

            return Map.of("accessToken", newAccessToken);
        }

        throw new RuntimeException("Invalid refresh token");
    }
}
