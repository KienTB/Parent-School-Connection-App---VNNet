package VNNet.VNNet.controller;

import VNNet.VNNet.dto.request.ChangePasswordRequest;
import VNNet.VNNet.dto.response.ApiResponse;
import VNNet.VNNet.dto.response.AuthenticationResponse;
import VNNet.VNNet.service.UserService;

import lombok.RequiredArgsConstructor;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api")
@RequiredArgsConstructor
public class ChangePasswordController {
    private final UserService userService;
    @PostMapping("/user/change-password")
    public ResponseEntity<ApiResponse<AuthenticationResponse>> changePassword(@RequestBody ChangePasswordRequest request) {
        Authentication authentication = SecurityContextHolder.getContext().getAuthentication();
        String phoneNumber = authentication.getName();

        userService.changePassword(
                phoneNumber,
                request.getOldPassword(),
                request.getNewPassword(),
                request.getConfirmPassword()
        );
        return ResponseEntity.ok(new ApiResponse<>(true, "Password changed successfully", null));
    }
}
