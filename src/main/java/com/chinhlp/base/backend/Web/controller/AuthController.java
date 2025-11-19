package com.chinhlp.base.backend.Web.controller;

import com.chinhlp.base.backend.entitys.Authen;
import com.chinhlp.base.backend.repository.AuthenRepository;
import jakarta.servlet.http.HttpSession;
import org.springframework.http.ResponseEntity;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/auth")
public class AuthController {

    private final AuthenRepository repo;

    public AuthController(AuthenRepository repo) {
        this.repo = repo;
    }

    // --------------------------
    // REGISTER
    // --------------------------
    @PostMapping("/register")
    public ResponseEntity<?> register(@RequestBody Authen req) {

        // Check existed user
        if (repo.findByUsername(req.getUsername()) != null) {
            return ResponseEntity
                    .status(400)
                    .body(Map.of("error", "Username already exists"));
        }

        // TODO: hash password nếu cần
        // req.setPassword(BCrypt.hashpw(req.getPassword(), BCrypt.gensalt()));

        Authen savedUser = repo.save(req);

        return ResponseEntity.ok(
                Map.of(
                        "message", "Register success",
                        "user", savedUser
                )
        );
    }

    // --------------------------
    // LOGIN
    // --------------------------
    @PostMapping("/login")
    public ResponseEntity<?> login(@RequestBody Authen req, HttpSession session) {

        Authen user = repo.findByUsername(req.getUsername());

        if (user == null) {
            return ResponseEntity.status(401).body(Map.of("error", "User not found"));
        }

        if (!user.getPassword().equals(req.getPassword())) {
            return ResponseEntity.status(401).body(Map.of("error", "Wrong password"));
        }

        // Lưu user vào session
        session.setAttribute("user", user);

        // Tạo Authentication
        UsernamePasswordAuthenticationToken auth =
                new UsernamePasswordAuthenticationToken(
                        user,
                        null,
                        List.of() // Role rỗng (chưa phân quyền)
                );

        // Set Authentication vào SecurityContext
        SecurityContextHolder.getContext().setAuthentication(auth);

        // 🔥 DÒNG CỰC QUAN TRỌNG 🔥
        session.setAttribute("SPRING_SECURITY_CONTEXT", SecurityContextHolder.getContext());

        return ResponseEntity.ok(
                Map.of(
                        "message","Login success",
                        "redirect","/admin/products"
                )
        );
    }


}
