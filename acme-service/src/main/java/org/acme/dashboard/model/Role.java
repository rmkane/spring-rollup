package org.acme.dashboard.model;

import lombok.Getter;
import lombok.RequiredArgsConstructor;

@Getter
@RequiredArgsConstructor
public enum Role {
    USER("U", "User", 1),
    MODERATOR("M", "Moderator", 2),
    ADMINISTRATOR("A", "Administrator", 3);

    private final String shortName;
    private final String fullName;
    private final int rank;
}
