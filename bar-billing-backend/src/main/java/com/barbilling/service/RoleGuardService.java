package com.barbilling.service;

import com.barbilling.model.UserRole;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.web.server.ResponseStatusException;

import java.util.Arrays;

@Service
public class RoleGuardService {
    public UserRole requireRole(String roleHeader, UserRole... allowed) {
        if (roleHeader == null || roleHeader.isBlank()) {
            throw new ResponseStatusException(HttpStatus.FORBIDDEN, "Missing X-USER-ROLE header");
        }

        UserRole role;
        try {
            role = UserRole.valueOf(roleHeader.trim().toUpperCase());
        } catch (IllegalArgumentException ex) {
            throw new ResponseStatusException(HttpStatus.FORBIDDEN, "Invalid role");
        }

        boolean ok = Arrays.stream(allowed).anyMatch(r -> r == role);
        if (!ok) throw new ResponseStatusException(HttpStatus.FORBIDDEN, "Role not allowed");
        return role;
    }
}
