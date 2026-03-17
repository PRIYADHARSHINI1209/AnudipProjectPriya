package com.cms.dao;
import com.cms.model.Complaint;
import com.cms.db.DBConnection;

import java.sql.*;


public class ComplaintDAO {
	public void addComplaint(Complaint c) {
        try (Connection con = DBConnection.getConnection()) {
            String sql = "INSERT INTO complaint(name, issue) VALUES (?, ?)";
            PreparedStatement ps = con.prepareStatement(sql);
            ps.setString(1, c.getName());
            ps.setString(2, c.getIssue());
            ps.executeUpdate();
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    // No List used here
    public void viewComplaints() {
        try (Connection con = DBConnection.getConnection()) {
            String sql = "SELECT * FROM complaint";
            Statement st = con.createStatement();
            ResultSet rs = st.executeQuery(sql);

            System.out.println("\nID | Name | Issue");
            System.out.println("-------------------------");

            while (rs.next()) {
                System.out.println(
                    rs.getInt("id") + " | " +
                    rs.getString("name") + " | " +
                    rs.getString("issue")
                );
            }

        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    public void deleteComplaint(int id) {
        try (Connection con = DBConnection.getConnection()) {
            String sql = "DELETE FROM complaint WHERE id=?";
            PreparedStatement ps = con.prepareStatement(sql);
            ps.setInt(1, id);
            ps.executeUpdate();
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

}
