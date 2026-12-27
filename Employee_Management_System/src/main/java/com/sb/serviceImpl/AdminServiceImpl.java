package com.sb.serviceImpl;

import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

import com.sb.entity.Admin;
import com.sb.repo.AdminRepo;
import com.sb.service.AdminService;

@Service
public class AdminServiceImpl implements AdminService {

    @Autowired
    private AdminRepo adminRepo;

    @Autowired
    private PasswordEncoder passwordEncoder;

    @Override
    public Admin saveAdmin(Admin admin) {

        if (adminRepo.existsByEmail(admin.getEmail())) {
            throw new RuntimeException("Email already exists");
        }

        admin.setPassword(passwordEncoder.encode(admin.getPassword()));
        admin.setActive(true);

        return adminRepo.save(admin);
    }

    @Override
    public List<Admin> getAllAdmins() {
        return adminRepo.findAll();
    }

    @Override
    public Optional<Admin> getAdminById(int id) {
        return adminRepo.findById(id);
    }

    @Override
    public Optional<Admin> searchAdmin(String name) {
        return adminRepo.findByFullNameContainingIgnoreCase(name);
    }

    @Override
    public Admin updateAdmin(Admin admin) {

        Admin existing = adminRepo.findById(admin.getAdminId())
                .orElseThrow(() -> new RuntimeException("Admin not found"));

        Optional<Admin> duplicate = adminRepo.findByEmail(admin.getEmail());

        if (duplicate.isPresent()
                && !duplicate.get().getAdminId().equals(admin.getAdminId())) {
            throw new RuntimeException("Email already exists");
        }

        existing.setFullName(admin.getFullName());
        existing.setEmail(admin.getEmail());
        existing.setActive(admin.getActive());

        if (admin.getPassword() != null &&
                !admin.getPassword().isBlank()) {

            existing.setPassword(passwordEncoder.encode(admin.getPassword()));
        }

        return adminRepo.save(existing);
    }

    @Override
    public void deleteAdmin(int id) {
        adminRepo.deleteById(id);
    }

    @Override
    public void changeStatus(int id) {

        Admin admin = adminRepo.findById(id)
                .orElseThrow(() -> new RuntimeException("Admin not found"));

        admin.setActive(!Boolean.TRUE.equals(admin.getActive()));

        adminRepo.save(admin);
    }
}
