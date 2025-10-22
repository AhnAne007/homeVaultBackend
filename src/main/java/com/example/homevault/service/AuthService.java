package com.example.homevault.service;

import com.example.homevault.core.utils.JwtUtil;
import com.example.homevault.model.dto.AuthResponse;
import lombok.RequiredArgsConstructor;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class AuthService {

//    private final UserRepository repository;
//
//    private final PasswordEncoder passwordEncoder;
//
//
//    private final JwtUtil jwtService;
//
////    @Autowired
////    private AuthenticationManager authenticationManager;
//
//
//    public String authenticate(AuthResponse request) {
//        //        authenticationManager.authenticate(
////                new UsernamePasswordAuthenticationToken(
////                        request.getEmail(),
////                        request.getPassword()
////                )
////        );
////        UserModel use
////        var user = repository.findUserByEmail(request.getEmail()).orElseThrow();
//        var jwtToken = jwtService.generateToken("Ahnuf");
//
//        return jwtToken;
//    }
//
//    public AuthenticationResponse register(RegisterRequest request){
//
//        //Need to implement the code where the userModel is get and then send it into the database
//        String password = passwordEncoder.encode(request.getPassword());
//        String name = request.getName();
//        String email = request.getEmail();
//        String role = Role.USER.name();
//
//        var jwtToken = jwtService.generateToken("Ahnuf");
//        return AuthenticationResponse.builder()
//                .token(jwtToken).build();
//    }
}
