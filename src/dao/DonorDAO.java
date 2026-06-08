package dao;

import model.BloodDonor;
import database.DatabaseConnection;
import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class DonorDAO {

    public void addDonor(BloodDonor donor) {
        String sql = "INSERT INTO donors (name, age, blood_group, phone, address) VALUES (?, ?, ?, ?, ?)";
        try (Connection conn = DatabaseConnection.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql)) {
            stmt.setString(1, donor.getName());
            stmt.setInt(2, donor.getAge());
            stmt.setString(3, donor.getBloodType());
            stmt.setString(4, donor.getPhone());
            stmt.setString(5, donor.getAddress());
            stmt.executeUpdate();
            System.out.println("Donor added successfully!");
        } catch (SQLException e) {
            System.out.println("Error adding donor: " + e.getMessage());
        }
    }

    public List<BloodDonor> getAllDonors() {
        List<BloodDonor> donors = new ArrayList<>();
        String sql = "SELECT * FROM donors";
        try (Connection conn = DatabaseConnection.getConnection();
             Statement stmt = conn.createStatement();
             ResultSet rs = stmt.executeQuery(sql)) {
            while (rs.next()) {
                BloodDonor donor = new BloodDonor(
                    rs.getInt("id"),
                    rs.getString("name"),
                    rs.getInt("age"),
                    rs.getString("blood_type"),
                    rs.getString("phone"),
                    rs.getString("address")
                );
                donors.add(donor);
            }
        } catch (SQLException e) {
            System.out.println("Error fetching donors: " + e.getMessage());
        }
        return donors;
    }

    public BloodDonor getDonorById(int id) {
        String sql = "SELECT * FROM donors WHERE id = ?";
        try (Connection conn = DatabaseConnection.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql)) {
            stmt.setInt(1, id);
            try (ResultSet rs = stmt.executeQuery()) {
                if (rs.next()) {
                    return new BloodDonor(
                        rs.getInt("id"),
                        rs.getString("name"),
                        rs.getInt("age"),
                        rs.getString("blood_type"),
                        rs.getString("phone"),
                        rs.getString("address")
                    );
                }
            }
        } catch (SQLException e) {
            System.out.println("Error fetching donor: " + e.getMessage());
        }
        return null;
    }

    public void updateDonor(int id, BloodDonor donor) {
        String sql = "UPDATE donors SET name = ?, age = ?, blood_type = ?, phone = ?, address = ? WHERE id = ?";
        try (Connection conn = DatabaseConnection.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql)) {
            stmt.setString(1, donor.getName());
            stmt.setInt(2, donor.getAge());
            stmt.setString(3, donor.getBloodType());
            stmt.setString(4, donor.getPhone());
            stmt.setString(5, donor.getAddress());
            stmt.setInt(6, id);
            stmt.executeUpdate();
            System.out.println("Donor updated successfully!");
        } catch (SQLException e) {
            System.out.println("Error updating donor: " + e.getMessage());
        }
    }

    public void deleteDonor(int id) {
        String sql = "DELETE FROM donors WHERE id = ?";
        try (Connection conn = DatabaseConnection.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql)) {
            stmt.setInt(1, id);
            stmt.executeUpdate();
            System.out.println("Donor deleted successfully!");
        } catch (SQLException e) {
            System.out.println("Error deleting donor: " + e.getMessage());
        }
    }

    public List<BloodDonor> searchByBloodType(String bloodType) {
        List<BloodDonor> donors = new ArrayList<>();
        String sql = "SELECT * FROM donors WHERE blood_type = ?";
        try (Connection conn = DatabaseConnection.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql)) {
            stmt.setString(1, bloodType);
            try (ResultSet rs = stmt.executeQuery()) {
                while (rs.next()) {
                    BloodDonor donor = new BloodDonor(
                        rs.getInt("id"),
                        rs.getString("name"),
                        rs.getInt("age"),
                        rs.getString("blood_type"),
                        rs.getString("phone"),
                        rs.getString("address")
                    );
                    donors.add(donor);
                }
            }
        } catch (SQLException e) {
            System.out.println("Error searching donors: " + e.getMessage());
        }
        return donors;
    }
}
