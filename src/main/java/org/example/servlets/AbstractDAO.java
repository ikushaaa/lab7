package org.example.servlets;

import java.sql.SQLException;
import java.util.List;
import java.util.concurrent.atomic.AtomicInteger;


public abstract class AbstractDAO<K, T extends Entity> {
    public abstract List<T> findAll() throws SQLException;
    public abstract T findEntityById(K id) throws SQLException;
    public abstract boolean delete(K id) throws SQLException;
    public abstract boolean create(T entity) throws SQLException;
    public abstract T update(T entity) throws SQLException;
}
