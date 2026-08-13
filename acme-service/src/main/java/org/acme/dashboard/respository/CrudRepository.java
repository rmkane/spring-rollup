package org.acme.dashboard.respository;

import java.util.List;

public interface CrudRepository<T, ID> {
    T findById(ID id);

    List<T> findAll();

    T save(T entity);
}
