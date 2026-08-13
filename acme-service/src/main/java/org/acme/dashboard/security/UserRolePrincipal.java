package org.acme.dashboard.security;

import java.security.Principal;
import java.util.Objects;

import org.acme.dashboard.model.Role;

public final class UserRolePrincipal implements Principal {

    private final Role role;

    public UserRolePrincipal(Role role) {
        this.role = Objects.requireNonNull(role, "role");
    }

    public Role getRole() {
        return role;
    }

    @Override
    public String getName() {
        return role.name();
    }
}
