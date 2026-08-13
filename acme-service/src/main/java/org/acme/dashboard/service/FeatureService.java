package org.acme.dashboard.service;

import java.util.List;

import org.acme.dashboard.model.Feature;
import org.acme.dashboard.model.Role;

public interface FeatureService {
    List<Feature> findAll();

    Feature findById(String id);

    Feature findByName(String name);

    List<Feature> findByRole(Role role);

    List<Feature> search(String query);

    Feature save(Feature feature);
}
