package com.example.homevault.controller.auth;

import com.example.homevault.core.globals.PathConstants;
import com.example.homevault.core.utils.JwtUtil;
import com.example.homevault.model.dto.AuthResponse;
import com.example.homevault.model.dto.LoginRequest;
import com.example.homevault.model.dto.RegisterRequest;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.BadCredentialsException;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.userdetails.User;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.security.provisioning.InMemoryUserDetailsManager;
import org.springframework.web.bind.annotation.*;

@RestController
@RequiredArgsConstructor
@RequestMapping(PathConstants.AUTH)
//@CrossOrigin(origins = "http://localhost:4200")
public class AuthController {
    private final AuthenticationManager authenticationManager;
    private final InMemoryUserDetailsManager userDetailsManager;
    private final BCryptPasswordEncoder passwordEncoder;
    private final JwtUtil jwtUtil;


//    private final AuthenticationService authenticationService;

    @PostMapping("/register")
    public ResponseEntity<?> register(@RequestBody RegisterRequest request) {
        if (userDetailsManager.userExists(request.username())) {
            return ResponseEntity.badRequest().body("User already exists");
        }

        UserDetails user = User.withUsername(request.username())
                .password(passwordEncoder.encode(request.password()))
                .roles("USER")
                .build();

        userDetailsManager.createUser(user);
        return ResponseEntity.ok("User registered successfully");
    }

    @PostMapping("/login")
    public ResponseEntity<?> login(@RequestBody LoginRequest request) {
        try {
            authenticationManager.authenticate(
                    new UsernamePasswordAuthenticationToken(request.username(), request.password())
            );

            String token = jwtUtil.generateToken(request.username());
            return ResponseEntity.ok(new AuthResponse(token, "Bearer", 12000L));

        } catch (BadCredentialsException e) {
            return ResponseEntity.status(401).body("Invalid username or password");
        }
    }


    //For signup the user
//    @PostMapping("/signup")
//    public ResponseEntity<?> signup(@RequestBody UserModel user) {
//        // Validate user credentials (hardcoded for demonstration)
//        if ("admin".equals(user.getName()) && "password".equals(user.getPassword())) {
//            String token = "Token"; // Replace with jwtUtil.generateToken(user.getName());
//            Map<String, String> response = new HashMap<>();
//            response.put("token", token); // Add the token to the response JSON
//            return ResponseEntity.ok(response);
//        }
//        if (user.getName() == null || user.getEmail() == null) {
//            throw new IllegalArgumentException("Name and Email are required fields");
//        }
//        UserModel newUser = userService.addUser(user);
//        return ResponseEntity.status(HttpStatus.CREATED).body(newUser);
//        //return ResponseEntity.status(401).body(Collections.singletonMap("error", "Invalid credentials"));
//    }


}