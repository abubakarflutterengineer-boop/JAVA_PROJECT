package dao;

import model.Department;
import DBConnection.DBConnection;
import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class DepartmentDAO {
    //add data method
    public void addDepartment(Department d) {
        String sql = "INSERT INTO department(id, name, headOfDepartment, totalTeachers, totalClasses) VALUES (?, ?, ?, ?, ?)";

        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {
            ps.setInt(1, d.getId());
            ps.setString(2, d.getName());
            ps.setString(3, d.getHeadOfDepartment());
            ps.setInt(4, d.getTotalTeachers());
            ps.setInt(5, d.getTotalClasses());
            ps.executeUpdate();

        } catch (SQLException e) {
            e.printStackTrace();
        }
    }
    //show data method
    public List<Department> getAllDepartments() {

        List<Department> list = new ArrayList<>();

        String sql = "SELECT * FROM department";

        try (Connection con = DBConnection.getConnection();
             Statement st = con.createStatement();
             ResultSet rs = st.executeQuery(sql)) {

            while (rs.next()) {

                Department d = new Department();

                d.setId(rs.getInt("Id"));
                d.setName(rs.getString("name"));
                d.setHeadOfDepartment(rs.getString("headOfDepartment"));
                d.setTotalTeachers(rs.getInt("totalTeachers"));
                d.setTotalClasses(rs.getInt("totalClasses"));

                list.add(d);
            }

        } catch (SQLException e) {
            e.printStackTrace();
        }

        return list;
    }
    //update data method
    public void updateDepartment(Department d) {

        String sql = "UPDATE department SET name=?, headOfDepartment=?, totalTeachers=?, totalClasses=? WHERE id=?";

        try (Connection con = DBConnection.getConnection();
            PreparedStatement ps = con.prepareStatement(sql)) {
            ps.setString(1, d.getName());
            ps.setString(2, d.getHeadOfDepartment());
            ps.setInt(3, d.getTotalTeachers());
            ps.setInt(4, d.getTotalClasses());
            ps.setInt(6, d.getId());
            ps.executeUpdate(); 

        } catch (SQLException e) {
            e.printStackTrace();
        }
    }
    //delete data method
    public void deleteDepartment(int id) {
        String sql = "DELETE FROM department WHERE id=?";
        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {
            ps.setInt(1, id);
            ps.executeUpdate();
        } catch (SQLException e) {
            e.printStackTrace();
        }
    }
}