package org.acme.dashboard.service.impl;

import java.util.List;

import org.springframework.stereotype.Service;

import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;

import org.acme.dashboard.model.Feature;
import org.acme.dashboard.model.Role;
import org.acme.dashboard.respository.FeatureRepository;
import org.acme.dashboard.service.FeatureService;

@Slf4j
@Service
@RequiredArgsConstructor
public class FeatureServiceImpl implements FeatureService {

    private final FeatureRepository featureRepository;

    @Override
    public List<Feature> findAll() {
        log.info("Finding all features");
        return featureRepository.findAll();
    }

    @Override
    public Feature findById(String id) {
        log.info("Finding feature by id: {}", id);
        return featureRepository.findById(id);
    }

    @Override
    public Feature findByName(String name) {
        log.info("Finding feature by name: {}", name);
        return featureRepository.findByName(name);
    }

    @Override
    public List<Feature> findByRole(Role role) {
        log.info("Finding features by role: {}", role);
        return featureRepository.findByRole(role);
    }

    @Override
    public List<Feature> search(String query) {
        log.info("Searching features by query: {}", query);
        return featureRepository.search(query);
    }

    @Override
    public Feature save(Feature feature) {
        log.info("Saving feature: {}", feature.name());
        return featureRepository.save(feature);
    }
}
