package org.example.servlets;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class ManufacturerDAO extends AbstractDAO<Integer, Manufacturer> {
    private Connection connection;

    public ManufacturerDAO(Connection connection) {
        this.connection = connection;
    }


    @Override
    public List<Manufacturer> findAll() throws SQLException {
        List<Manufacturer> manufacturers = new ArrayList<>();
        String sql = "SELECT * FROM manufacturer";
        try (Statement st = connection.createStatement();
             ResultSet rs = st.executeQuery(sql)) {
            while (rs.next()) {
                Manufacturer m = new Manufacturer(
                        rs.getInt("id"),
                        rs.getString("name"),
                        rs.getString("country")
                );
                manufacturers.add(m);
            }
        }
        return manufacturers;
    }

    @Override
    public Manufacturer findEntityById(Integer id) throws SQLException {
        String sql = "SELECT * FROM manufacturer WHERE id=?";
        try (PreparedStatement ps = connection.prepareStatement(sql)) {
            ps.setInt(1, id);
            ResultSet rs = ps.executeQuery();
            if (rs.next()) {
                return new Manufacturer(
                        rs.getInt("id"),
                        rs.getString("name"),
                        rs.getString("country")
                );
            }
        }
        return null;
    }

    @Override
    public boolean create(Manufacturer manufacturer) throws SQLException {
        String sql = "INSERT INTO manufacturer(name, country) VALUES(?, ?)";
        try (PreparedStatement ps = connection.prepareStatement(sql)) {
            ps.setString(1, manufacturer.getName());
            ps.setString(2, manufacturer.getCountry());
            return ps.executeUpdate() > 0;
        }
    }

    @Override
    public Manufacturer update(Manufacturer manufacturer) throws SQLException {
        String sql = "UPDATE manufacturer SET name=?, country=? WHERE id=?";
        try (PreparedStatement ps = connection.prepareStatement(sql)) {
            ps.setString(1, manufacturer.getName());
            ps.setString(2, manufacturer.getCountry());
            ps.setInt(3, manufacturer.getId());
            ps.executeUpdate();
            return manufacturer;
        }
    }

    @Override
    public boolean delete(Integer id) throws SQLException {
        String sql = "DELETE FROM manufacturer WHERE id=?";
        try (PreparedStatement ps = connection.prepareStatement(sql)) {
            ps.setInt(1, id);
            return ps.executeUpdate() > 0;
        }
    }

    public List<String> findBrandsByCountry(String country) throws SQLException {
        List<String> brands = new ArrayList<>();
        String sql = "SELECT w.brand FROM watch w JOIN manufacturer m ON w.manufacturer_id = m.id WHERE m.country=?";
        try (PreparedStatement ps = connection.prepareStatement(sql)) {
            ps.setString(1, country);
            ResultSet rs = ps.executeQuery();
            while (rs.next()) {
                brands.add(rs.getString("brand"));
            }
        }
        return brands;
    }

    public List<Manufacturer> findManufacturersByTotalSum(double maxSum) throws SQLException {
        List<Manufacturer> list = new ArrayList<>();
        String sql = " SELECT m.id, m.name, m.country, SUM(w.price*w.quantity) as total FROM manufacturer m JOIN watch w ON w.manufacturer_id=m.id GROUP BY m.id, m.name, m.country HAVING total <= ?";
        try (PreparedStatement ps = connection.prepareStatement(sql)) {
            ps.setDouble(1, maxSum);
            ResultSet rs = ps.executeQuery();
            while (rs.next()) {
                Manufacturer m = new Manufacturer(
                        rs.getInt("id"),
                        rs.getString("name"),
                        rs.getString("country")
                );
                list.add(m);
            }
        }
        return list;
    }
}
