package org.acme.dashboard.service.impl;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNull;

import java.util.Arrays;
import java.util.List;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import org.acme.dashboard.model.Role;

class RollupServiceImplTest {

    private RollupServiceImpl rollupService;

    @BeforeEach
    void setUp() {
        rollupService = new RollupServiceImpl();
    }

    @Test
    void rollup_returnsHighestRole() {
        Role result = rollupService.rollup(
                List.of("USER", "MODERATOR", "ADMINISTRATOR"));

        assertEquals(Role.ADMINISTRATOR, result);
    }

    @Test
    void rollup_ignoresUnknownAndNullEntries() {
        Role result = rollupService.rollup(
                Arrays.asList("USER", null, "not-a-role", "MODERATOR"));

        assertEquals(Role.MODERATOR, result);
    }

    @Test
    void rollup_normalizesCaseAndWhitespace() {
        Role result = rollupService.rollup(List.of(" user ", "moderator"));

        assertEquals(Role.MODERATOR, result);
    }

    @Test
    void rollup_empty_returnsNull() {
        assertNull(rollupService.rollup(List.of()));
        assertNull(rollupService.rollup(Arrays.asList(null, "bogus")));
    }
}
