package com.auto.eclaim.controller;

import com.auto.eclaim.dto.CustomerSyncRequest;
import com.auto.eclaim.dto.InternalUserRequest;
import com.auto.eclaim.entity.Policy;
import com.auto.eclaim.entity.Role;
import com.auto.eclaim.entity.User;
import com.auto.eclaim.repository.PolicyRepository;
import com.auto.eclaim.repository.RoleRepository;
import com.auto.eclaim.repository.UserRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.Authentication;
import org.springframework.web.bind.annotation.*;

import java.util.Map;
import java.util.Optional;

@RestController
@RequestMapping("/api/auth")
@RequiredArgsConstructor
public class AuthController {

    private final UserRepository userRepository;
    private final RoleRepository roleRepository;
    private final PolicyRepository policyRepository;

    
    @PostMapping("/customer-sync")
    public ResponseEntity<?> customerSync(@RequestBody CustomerSyncRequest request) {

        // 1. Validate policy
        Policy policy = policyRepository.findByPolicyNumber(request.getPolicyNumber())
                .orElseThrow(() -> new RuntimeException("Invalid policy number"));

        if (!policy.getEmail().equalsIgnoreCase(request.getEmail())) {
            throw new RuntimeException("Email does not match policy");
        }

        // 2. Check if user exists
        Optional<User> existingUser =
                userRepository.findByEmail(request.getEmail());

        if (existingUser.isPresent()) {
            return ResponseEntity.ok(existingUser.get());
        }

        // 3. Create user
        User user = new User();
        user.setEmail(request.getEmail());

        // firebaseUid will be set later during login
        user.setFirebaseUid(null);

        Role role = roleRepository.findByName("CUSTOMER")
                .orElseThrow();

        user.getRoles().add(role);

        userRepository.save(user);

        return ResponseEntity.ok(user);
    }

    @PostMapping("/internal-user")
    public ResponseEntity<?> createInternalUser(@RequestBody InternalUserRequest request) {

        User user = new User();
        user.setEmail(request.getEmail());

        Role role = roleRepository.findByName(request.getRole().toUpperCase())
                .orElseThrow(() -> new RuntimeException("Invalid role"));

        user.getRoles().add(role);

        userRepository.save(user);

        return ResponseEntity.ok(user);
    }

    @GetMapping("/me")
    public ResponseEntity<?> me(Authentication authentication) {

        Long userId = (Long) authentication.getPrincipal();

        User user = userRepository.findById(userId)
                .orElseThrow();

        return ResponseEntity.ok(
                Map.of(
                        "id", user.getId(),
                        "email", user.getEmail(),
                        "roles", user.getRoles().stream()
                                .map(Role::getName)
                                .toList()
                )
        );
    }
}
