package org.acme.dashboard.service;

import java.util.List;

import org.acme.dashboard.model.Role;

public interface RollupService {

    /**
     * Returns the highest role among the given roles.
     *
     * @return the highest role, or {@code null} if the list is empty or only nulls
     */
    Role rollup(List<String> roles);
}
