package org.acme.dashboard.service.impl;

import java.util.Comparator;
import java.util.List;
import java.util.Objects;

import org.springframework.stereotype.Service;

import lombok.extern.slf4j.Slf4j;

import org.acme.dashboard.model.Role;
import org.acme.dashboard.service.RollupService;

@Slf4j
@Service
public class RollupServiceImpl implements RollupService {

    @Override
    public Role rollup(List<String> roles) {
        log.info("Rolling up roles: {}", roles);

        Role highestRole = roles.stream()
                .map(role -> parseRole(role))
                .filter(Objects::nonNull)
                .max(Comparator.comparingInt(Role::getRank))
                .orElse(null);

        log.info("Highest role: {}", highestRole);
        return highestRole;
    }

    private Role parseRole(String role) {
        if (role == null || role.isBlank()) {
            return null;
        }
        try {
            return Role.valueOf(role.trim().toUpperCase());
        } catch (IllegalArgumentException e) {
            return null;
        }
    }
}
