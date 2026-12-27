package com.sb.serviceImpl;

import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

import com.sb.entity.HR;
import com.sb.repo.HRRepo;
import com.sb.service.HRService;

@Service
public class HRServiceImpl implements HRService {

    @Autowired
    private HRRepo hrRepo;

    @Autowired
    private PasswordEncoder passwordEncoder;

    @Override
    public HR saveHR(HR hr) {

        if (hrRepo.existsByEmail(hr.getEmail())) {
            throw new RuntimeException("Email already exists");
        }

        hr.setPassword(passwordEncoder.encode(hr.getPassword()));
        hr.setActive(true);

        return hrRepo.save(hr);
    }

    @Override
    public List<HR> getAllHR() {
        return hrRepo.findAll();
    }

    @Override
    public Optional<HR> getHRById(int id) {
        return hrRepo.findById(id);
    }

    @Override
    public Optional<HR> searchHR(String name) {
        return hrRepo.findByFullNameContainingIgnoreCase(name);
    }

    @Override
    public HR updateHR(HR hr) {

        HR existing = hrRepo.findById(hr.getHrId())
                .orElseThrow(() -> new RuntimeException("HR not found"));

        existing.setFullName(hr.getFullName());
        existing.setEmail(hr.getEmail());
        existing.setActive(hr.getActive());

        // Update password only when a new password is entered
        if (hr.getPassword() != null && !hr.getPassword().isBlank()) {
            existing.setPassword(
                    passwordEncoder.encode(hr.getPassword()));
        }

        return hrRepo.save(existing);
    }

    @Override
    public void deleteHR(int id) {
        hrRepo.deleteById(id);
    }

    @Override
    public HR changeStatus(int id) {

        HR hr = hrRepo.findById(id)
                .orElseThrow(() -> new RuntimeException("HR not found"));

        hr.setActive(!Boolean.TRUE.equals(hr.getActive()));

        return hrRepo.save(hr);
    }
}