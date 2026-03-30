package com.hutech.bookstore.services;

import com.hutech.bookstore.models.Role;
import com.hutech.bookstore.models.User;
import com.hutech.bookstore.repositories.RoleRepository;
import com.hutech.bookstore.repositories.UserRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

@Service
public class UserService {

    @Autowired
    private UserRepository userRepository;

    @Autowired
    private RoleRepository roleRepository;

    @Autowired
    private PasswordEncoder passwordEncoder;

    public void save(User user) {
        // Mã hóa mật khẩu trước khi lưu
        user.setPassword(passwordEncoder.encode(user.getPassword()));

        // Gán quyền mặc định là USER (Nếu chưa có trong DB thì tự tạo)
        Role role = roleRepository.findByName("USER");
        if (role == null) {
            role = new Role();
            role.setName("USER");
            roleRepository.save(role);
        }
        
        user.getRoles().add(role);
        userRepository.save(user);
    }
}