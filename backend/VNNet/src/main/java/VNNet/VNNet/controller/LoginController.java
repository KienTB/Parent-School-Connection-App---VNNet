package VNNet.VNNet.controller;

import VNNet.VNNet.dto.request.LoginRequest;
import VNNet.VNNet.dto.response.ApiResponse;
import VNNet.VNNet.dto.response.AuthenticationResponse;
import VNNet.VNNet.service.UserService;

import com.fasterxml.jackson.core.JsonProcessingException;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api")
public class LoginController {
    private static final Logger logger = LoggerFactory.getLogger(LoginController.class);

    @Autowired
    private UserService userService;

    @PostMapping(value = "/user/login", produces = "application/json")
    public ResponseEntity<ApiResponse<AuthenticationResponse>> login(@RequestBody LoginRequest loginRequest) throws JsonProcessingException {
        logger.info("Login attempt for phone number: {}", loginRequest.getPhoneNumber());
        AuthenticationResponse authResponse = userService.login(
                loginRequest.getPhoneNumber(),
                loginRequest.getPassword()
        );
        logger.info("Login successful for phone number: {}", loginRequest.getPhoneNumber());
        return ResponseEntity.ok(new ApiResponse<>(true, "Login successful", authResponse));
    }
}
