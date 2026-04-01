package VNNet.VNNet.controller;

import VNNet.VNNet.dto.request.RefreshTokenRequest;
import VNNet.VNNet.dto.response.AuthenticationResponse;
import VNNet.VNNet.exception.AppException;
import VNNet.VNNet.exception.ErrorCode;
import VNNet.VNNet.model.RefreshToken;
import VNNet.VNNet.model.User;
import VNNet.VNNet.service.JwtService;
import VNNet.VNNet.service.RefreshTokenService;
import VNNet.VNNet.service.UserService;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/auth")
public class AuthenticationController {
    @Autowired
    private RefreshTokenService refreshTokenService;
    @Autowired
    private JwtService jwtService;
    @Autowired
    private UserService userService;
    @PostMapping(value = "/refresh", produces = {"application/json"})
    public ResponseEntity<AuthenticationResponse> refreshToken(@RequestBody RefreshTokenRequest refreshTokenRequest) {
        RefreshToken refreshToken = refreshTokenService.findByToken(refreshTokenRequest.getRefreshToken())
                .orElseThrow(() -> new AppException(ErrorCode.AUTH_UNAUTHORIZED, "Refresh token does not exist"));

        refreshTokenService.verifyExpiration(refreshToken);

        User user = refreshToken.getUser();

        UserDetails userDetails = org.springframework.security.core.userdetails.User
                .withUsername(user.getPhoneNumber())
                .password(user.getPassword())
                .authorities(user.getRole())
                .build();

        String accessToken = jwtService.generateToken(userDetails);

        return ResponseEntity.ok(AuthenticationResponse.builder()
                .token(accessToken)
                .userId(user.getUserId())
                .refreshToken(refreshToken.getToken())
                .build());
    }
}

