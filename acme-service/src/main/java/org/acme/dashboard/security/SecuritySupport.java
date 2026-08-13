package org.acme.dashboard.security;

import org.springframework.security.core.Authentication;
import org.springframework.security.core.context.SecurityContextHolder;

import lombok.experimental.UtilityClass;

import org.acme.dashboard.model.Feature;
import org.acme.dashboard.model.Role;

@UtilityClass
public final class SecuritySupport {

    public static Role currentRole() {
        Authentication authentication = SecurityContextHolder.getContext().getAuthentication();
        if (authentication == null || !(authentication.getPrincipal() instanceof UserRolePrincipal principal)) {
            return null;
        }
        return principal.getRole();
    }

    public static boolean canView(Feature feature, Role viewer) {
        return feature != null && viewer != null && feature.role().getRank() <= viewer.getRank();
    }
}
