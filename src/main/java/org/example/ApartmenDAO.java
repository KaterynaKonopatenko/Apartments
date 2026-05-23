package org.example;

import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;
import java.util.ArrayList;
import java.util.List;

public class ApartmenDAO extends AbstractDAO<Apartment> {

    public ApartmenDAO() throws SQLException {
        initTable();
    }

    private void initTable() throws SQLException {
        Statement stmt = connection.createStatement();
        stmt.execute("CREATE TABLE IF NOT EXISTS apartments (" +
                "id INT AUTO_INCREMENT PRIMARY KEY," +
                "district VARCHAR(50)," +
                "address VARCHAR(100)," +
                "area DOUBLE," +
                "rooms INT," +
                "price DOUBLE)");
        stmt.close();
    }

    @Override
    public void add(Apartment apartment) throws SQLException {
        PreparedStatement ps = connection.prepareStatement(
                "INSERT INTO apartments (district, address, area, rooms, price) VALUES (?,?,?,?,?)");
        ps.setString(1, apartment.getDistrict());
        ps.setString(2, apartment.getAddress());
        ps.setDouble(3, apartment.getArea());
        ps.setInt(4, apartment.getRooms());
        ps.setDouble(5, apartment.getPrice());
        ps.executeUpdate();
        ps.close();
    }

    @Override
    public List<Apartment> getAll() throws SQLException{
        List<Apartment> apartments = new ArrayList<>();
        Statement stmt = connection.createStatement();
        ResultSet rs = stmt.executeQuery("SELECT * FROM apartments");
        while(rs.next()) {
            Apartment apartment = new Apartment(
                    rs.getString("district"),
                    rs.getString("address"),
                    rs.getDouble("area"),
                    rs.getInt("rooms"),
                    rs.getDouble("price"));
            apartment.setId(rs.getInt("id"));
            apartments.add(apartment);
        }
        rs.close();
        stmt.close();
        return apartments;
    }

    public List<Apartment> getByPrice(double from, double to) throws SQLException {
        List<Apartment> apartments = new ArrayList<>();
        PreparedStatement ps = connection.prepareStatement("SELECT * FROM apartments WHERE price >= ? AND price <= ?");
        ps.setDouble(1, from);
        ps.setDouble(2, to);
        ResultSet rs = ps.executeQuery();
        while(rs.next()) {
            Apartment apartment = new Apartment(
                    rs.getString("district"),
                    rs.getString("address"),
                    rs.getDouble("area"),
                    rs.getInt("rooms"),
                    rs.getDouble("price"));
            apartment.setId(rs.getInt("id"));
            apartments.add(apartment);
        }
        rs.close();
        ps.close();
        return apartments;
    }

    public List<Apartment> getByArea(double minArea) throws SQLException {
        List<Apartment> apartments = new ArrayList<>();
        PreparedStatement ps = connection.prepareStatement("SELECT * FROM apartments WHERE area > ?");
        ps.setDouble(1, minArea);
        ResultSet rs = ps.executeQuery();
        while(rs.next()) {
            Apartment apartment = new Apartment(
                    rs.getString("district"),
                    rs.getString("address"),
                    rs.getDouble("area"),
                    rs.getInt("rooms"),
                    rs.getDouble("price"));
            apartment.setId(rs.getInt("id"));
            apartments.add(apartment);
        }
        rs.close();
        ps.close();
        return apartments;
    }
}
