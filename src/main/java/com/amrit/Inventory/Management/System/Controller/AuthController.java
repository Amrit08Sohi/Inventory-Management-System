package com.amrit.Inventory.Management.System.Controller;

import com.amrit.Inventory.Management.System.DTO.LoginRequestDTO;
import com.amrit.Inventory.Management.System.DTO.LoginResponseDTO;
import com.amrit.Inventory.Management.System.DTO.SignUpRequestDTO;
import com.amrit.Inventory.Management.System.Model.User;
import com.amrit.Inventory.Management.System.Repository.UserRepository;
import com.amrit.Inventory.Management.System.Service.JwtService;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.apache.juli.logging.Log;
import org.apache.juli.logging.LogFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.HttpStatusCode;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/auth")
@RequiredArgsConstructor
public class AuthController {

    Log log = LogFactory.getLog(AuthController.class);
    private final PasswordEncoder passwordEncoder;
    private final AuthenticationManager authenticationManager;
    private final UserRepository userRepository;
    private final JwtService jwtService;

    @PostMapping(value = "/login")
    public LoginResponseDTO login(@Valid @RequestBody LoginRequestDTO requestDTO) {
        log.info("You are under login ");
        log.info(requestDTO.toString());
        Authentication authentication = authenticationManager.authenticate(new UsernamePasswordAuthenticationToken(
                requestDTO.getEmail(), requestDTO.getPassword()
        ));

        if(authentication == null) {
            return new LoginResponseDTO("pass invalid", 401);
        }


        UserDetails user = (UserDetails) authentication.getPrincipal();
        log.info("UserDetails : " + user.toString());
        String token = jwtService.generateToken(user, requestDTO.getEmail());
        log.info("token : " + token);
        return new LoginResponseDTO(token, 200);
    }

    @PostMapping("/signup")
    public String signUp(@Valid @RequestBody SignUpRequestDTO requestDTO) throws Exception {
        if(userRepository.findByEmail(requestDTO.getEmail()).isPresent()) {
            throw new Exception("User already exist");
        }

        User user = User.builder()
                .username(requestDTO.getUsername())
                .password(passwordEncoder.encode(requestDTO.getPassword()))
                .email(requestDTO.getEmail())
                .build();

        userRepository.save(user);

        return "User registered successfully.";

    }
}
