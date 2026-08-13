package org.acme.dashboard.security;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

import org.acme.dashboard.model.Feature;
import org.acme.dashboard.model.Role;

class SecuritySupportTest {

    @Test
    void canView_allowsEqualOrLowerRankFeatures() {
        Feature userFeature = new Feature("1", "dashboard", Role.USER);
        Feature modFeature = new Feature("2", "reports", Role.MODERATOR);
        Feature adminFeature = new Feature("3", "admin-panel", Role.ADMINISTRATOR);

        assertTrue(SecuritySupport.canView(userFeature, Role.USER));
        assertFalse(SecuritySupport.canView(modFeature, Role.USER));
        assertFalse(SecuritySupport.canView(adminFeature, Role.USER));

        assertTrue(SecuritySupport.canView(userFeature, Role.MODERATOR));
        assertTrue(SecuritySupport.canView(modFeature, Role.MODERATOR));
        assertFalse(SecuritySupport.canView(adminFeature, Role.MODERATOR));

        assertTrue(SecuritySupport.canView(adminFeature, Role.ADMINISTRATOR));
    }

    @Test
    void roleRanks_areOrdered() {
        assertTrue(Role.USER.getRank() < Role.MODERATOR.getRank());
        assertTrue(Role.MODERATOR.getRank() < Role.ADMINISTRATOR.getRank());
        assertEquals(1, Role.USER.getRank());
    }
}
