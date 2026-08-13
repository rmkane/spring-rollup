package org.acme.dashboard.respository.impl;

import java.util.ArrayList;
import java.util.Comparator;
import java.util.HashMap;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.stream.Collectors;

import org.springframework.stereotype.Repository;

import org.acme.dashboard.model.Feature;
import org.acme.dashboard.model.Role;
import org.acme.dashboard.respository.FeatureRepository;

@Repository
public class FeatureRepositoryImpl implements FeatureRepository {

    private final Map<String, Feature> features = new HashMap<>();

    @Override
    public Feature findById(String id) {
        return features.get(id);
    }

    @Override
    public List<Feature> findAll() {
        return sorted(new ArrayList<>(features.values()));
    }

    @Override
    public Feature save(Feature feature) {
        features.put(feature.id(), feature);
        return feature;
    }

    @Override
    public Feature findByName(String name) {
        return features.values().stream()
                .filter(feature -> feature.name().equals(name))
                .findFirst()
                .orElse(null);
    }

    @Override
    public List<Feature> findByRole(Role role) {
        return sorted(features.values().stream()
                .filter(feature -> feature.role().equals(role))
                .collect(Collectors.toList()));
    }

    @Override
    public List<Feature> search(String query) {
        String normalized = query.toLowerCase(Locale.ROOT);
        return sorted(features.values().stream()
                .filter(feature -> feature.name().toLowerCase(Locale.ROOT).contains(normalized))
                .collect(Collectors.toList()));
    }

    private static List<Feature> sorted(List<Feature> features) {
        return features.stream()
                .sorted(Comparator.comparing(Feature::name))
                .collect(Collectors.toList());
    }
}
