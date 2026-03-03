package com.fabulous.weatherforecastpj.service;

import com.fabulous.weatherforecastpj.model.User;
import com.fabulous.weatherforecastpj.repository.UserRepository;
import com.fabulous.weatherforecastpj.security.JwtUtils;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

@Service
public class AuthService {
    private final AuthenticationManager authenticationManager;
    private final UserRepository userRepository;
    private final PasswordEncoder passwordEncoder;
    private final JwtUtils jwtUtils;

    public AuthService(AuthenticationManager authenticationManager, UserRepository userRepository,
                       PasswordEncoder passwordEncoder, JwtUtils jwtUtils) {
        this.authenticationManager = authenticationManager;
        this.userRepository = userRepository;
        this.passwordEncoder = passwordEncoder;
        this.jwtUtils = jwtUtils;
    }

    // Logic Đăng ký
    public String registerUser(String email, String password) {
        if (userRepository.existsByEmail(email)) {
            // Ném ra ngoại lệ để Controller bắt lấy và trả về mã lỗi 400
            throw new RuntimeException("Lỗi: Email đã được sử dụng!");
        }

        User user = new User();
        user.setEmail(email);
        user.setPassword(passwordEncoder.encode(password));
        userRepository.save(user);

        return "Đăng ký tài khoản thành công!";
    }

    // Logic Đăng nhập
    public String loginUser(String email, String password) {
        // Xác thực người dùng
        authenticationManager.authenticate(
                new UsernamePasswordAuthenticationToken(email, password)
        );

        // Nếu xác thực thành công (không bị văng lỗi), tiến hành tạo Token
        return jwtUtils.generateToken(email);
    }
}
