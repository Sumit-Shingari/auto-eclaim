package com.auto.eclaim.controller;

import com.auto.eclaim.dto.FirebaseUserCreateRequest;
import com.auto.eclaim.entity.Role;
import com.auto.eclaim.entity.User;
import com.auto.eclaim.repository.RoleRepository;
import com.auto.eclaim.repository.UserRepository;
import com.google.firebase.auth.FirebaseAuth;
import com.google.firebase.auth.UserRecord;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/firebase")
@RequiredArgsConstructor
public class FirebaseUserController {

    private final UserRepository userRepository;
    private final RoleRepository roleRepository;

    @PostMapping("/create-user")
    public ResponseEntity<?> createFirebaseUser(
            @RequestBody FirebaseUserCreateRequest request) {

        try {
            UserRecord.CreateRequest firebaseRequest =
                    new UserRecord.CreateRequest()
                            .setEmail(request.getEmail())
                            .setPassword(request.getPassword());

            UserRecord userRecord =
                    FirebaseAuth.getInstance().createUser(firebaseRequest);

            String firebaseUid = userRecord.getUid();

            User user = userRepository.findByEmail(request.getEmail())
                    .orElseGet(User::new);

            user.setEmail(request.getEmail());
            user.setFirebaseUid(firebaseUid);

            if (request.getRole() != null) {
                Role role = roleRepository.findByName(request.getRole().toUpperCase())
                        .orElseThrow(() -> new RuntimeException("Invalid role"));

                user.getRoles().add(role);
            }

            userRepository.save(user);

            return ResponseEntity.ok(userRecord);

        } catch (Exception e) {
            return ResponseEntity.badRequest().body(e.getMessage());
        }
    }
}
