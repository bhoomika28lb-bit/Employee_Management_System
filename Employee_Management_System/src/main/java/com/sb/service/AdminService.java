package com.sb.service;

import java.util.List;
import java.util.Optional;

import com.sb.entity.Admin;

public interface AdminService {

    Admin saveAdmin(Admin admin);

    List<Admin> getAllAdmins();

    Optional<Admin> getAdminById(int id);

    Optional<Admin> searchAdmin(String name);

    Admin updateAdmin(Admin admin);

    void deleteAdmin(int id);

    void changeStatus(int id);
}
