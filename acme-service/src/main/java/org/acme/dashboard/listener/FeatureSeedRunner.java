package org.acme.dashboard.listener;

import java.util.List;

import org.springframework.boot.ApplicationArguments;
import org.springframework.boot.ApplicationRunner;
import org.springframework.core.annotation.Order;
import org.springframework.stereotype.Component;

import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;

import org.acme.dashboard.model.Feature;
import org.acme.dashboard.model.Role;
import org.acme.dashboard.service.FeatureService;

@Slf4j
@Component
@Order(1)
@RequiredArgsConstructor
public class FeatureSeedRunner implements ApplicationRunner {

    private final FeatureService featureService;

    @Override
    public void run(ApplicationArguments args) {
        List<Feature> seedFeatures = List.of(
                new Feature("1", "dashboard", Role.USER),
                new Feature("2", "profile", Role.USER),
                new Feature("3", "notifications", Role.USER),
                new Feature("4", "settings", Role.USER),
                new Feature("5", "billing", Role.USER),
                new Feature("6", "help-center", Role.USER),
                new Feature("7", "reports", Role.MODERATOR),
                new Feature("8", "audit-log", Role.MODERATOR),
                new Feature("9", "moderation", Role.MODERATOR),
                new Feature("10", "team-management", Role.MODERATOR),
                new Feature("11", "analytics", Role.MODERATOR),
                new Feature("12", "content-review", Role.MODERATOR),
                new Feature("13", "admin-panel", Role.ADMINISTRATOR),
                new Feature("14", "user-management", Role.ADMINISTRATOR),
                new Feature("15", "system-config", Role.ADMINISTRATOR),
                new Feature("16", "security-policies", Role.ADMINISTRATOR),
                new Feature("17", "feature-flags", Role.ADMINISTRATOR),
                new Feature("18", "integrations", Role.ADMINISTRATOR));

        seedFeatures.forEach(featureService::save);
        log.info("Seeded {} features", seedFeatures.size());
    }
}
