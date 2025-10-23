package org.example.servlets;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class WatchDAO extends AbstractDAO<Integer, Watch> {
    private Connection connection;

    public WatchDAO(Connection connection) {
        this.connection = connection;
    }


    @Override
    public List<Watch> findAll() throws SQLException {
        List<Watch> watches = new ArrayList<>();
        String sql = "SELECT * FROM watch";
        try (Statement st = connection.createStatement();
             ResultSet rs = st.executeQuery(sql)) {
            while (rs.next()) {
                Watch w = new Watch();
                w.setId(rs.getInt("id"));
                w.setBrand(rs.getString("brand"));
                w.setType(rs.getString("type"));
                w.setPrice(rs.getDouble("price"));
                w.setQuantity(rs.getInt("quantity"));
                watches.add(w);
            }
        }
        return watches;
    }

    @Override
    public Watch findEntityById(Integer id) throws SQLException {
        String sql = "SELECT * FROM watch WHERE id=?";
        try (PreparedStatement ps = connection.prepareStatement(sql)) {
            ps.setInt(1, id);
            ResultSet rs = ps.executeQuery();
            if (rs.next()) {
                Watch w = new Watch();
                w.setId(rs.getInt("id"));
                w.setBrand(rs.getString("brand"));
                w.setType(rs.getString("type"));
                w.setPrice(rs.getDouble("price"));
                w.setQuantity(rs.getInt("quantity"));
                return w;
            }
        }
        return null;
    }

    @Override
    public boolean create(Watch watch) throws SQLException {
        String sql = "INSERT INTO watch(brand, type, price, quantity, manufacturer_id) VALUES(?,?,?,?,?)";
        try (PreparedStatement ps = connection.prepareStatement(sql)) {
            ps.setString(1, watch.getBrand());
            ps.setString(2, watch.getType());
            ps.setDouble(3, watch.getPrice());
            ps.setInt(4, watch.getQuantity());
            ps.setInt(5, watch.getManufacturer().getId());
            return ps.executeUpdate() > 0;
        }
    }

    @Override
    public Watch update(Watch watch) throws SQLException {
        String sql = "UPDATE watch SET brand=?, type=?, price=?, quantity=?, manufacturer_id=? WHERE id=?";
        try (PreparedStatement ps = connection.prepareStatement(sql)) {
            ps.setString(1, watch.getBrand());
            ps.setString(2, watch.getType());
            ps.setDouble(3, watch.getPrice());
            ps.setInt(4, watch.getQuantity());
            ps.setInt(5, watch.getManufacturer().getId());
            ps.setInt(6, watch.getId());
            ps.executeUpdate();
            return watch;
        }
    }

    @Override
    public boolean delete(Integer id) throws SQLException {
        String sql = "DELETE FROM watch WHERE id=?";
        try (PreparedStatement ps = connection.prepareStatement(sql)) {
            ps.setInt(1, id);
            return ps.executeUpdate() > 0;
        }
    }

    public List<String> findBrandsByType(String type) throws SQLException {
        List<String> brands = new ArrayList<>();
        String sql = "SELECT brand FROM watch WHERE type=?";
        try (PreparedStatement ps = connection.prepareStatement(sql)) {
            ps.setString(1, type);
            ResultSet rs = ps.executeQuery();
            while (rs.next()) {
                brands.add(rs.getString("brand"));
            }
        }
        return brands;
    }

    public List<Watch> findMechanicalWatchesUnderPrice(double maxPrice) throws SQLException {
        List<Watch> watches = new ArrayList<>();
        String sql = "SELECT * FROM watch WHERE type='Механические' AND price<=?";
        try (PreparedStatement ps = connection.prepareStatement(sql)) {
            ps.setDouble(1, maxPrice);
            ResultSet rs = ps.executeQuery();
            while (rs.next()) {
                Watch w = new Watch();
                w.setId(rs.getInt("id"));
                w.setBrand(rs.getString("brand"));
                w.setType(rs.getString("type"));
                w.setPrice(rs.getDouble("price"));
                w.setQuantity(rs.getInt("quantity"));
                watches.add(w);
            }
        }
        return watches;
    }
}
