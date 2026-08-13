package org.acme.dashboard.respository;

import java.util.List;

import org.acme.dashboard.model.Feature;
import org.acme.dashboard.model.Role;

public interface FeatureRepository extends CrudRepository<Feature, String> {
    Feature findByName(String name);

    List<Feature> findByRole(Role role);

    List<Feature> search(String query);
}
