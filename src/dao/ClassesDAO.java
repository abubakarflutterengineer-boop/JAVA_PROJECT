package dao;

import model.Classes;
import DBConnection.DBConnection;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class ClassesDAO {
    //add data method
    public void addClass(Classes c) {
        String sql = "INSERT INTO classes(id, className, department, semester, section, totalStudents) VALUES (?, ?, ?, ?, ?,?)";
        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {
            ps.setInt(1, c.getId());
            ps.setString(2, c.getClassName());
            ps.setString(3, c.getDepartment());
            ps.setInt(4, c.getSemester());
            ps.setString(5, c.getSection());
            ps.setInt(6, c.getTotalStudents());
            ps.executeUpdate();

        } catch (SQLException e) {
            e.printStackTrace();
        }
    }
    //show data method
    public List<Classes> getAllClasses() {

        List<Classes> list = new ArrayList<>();

        String sql = "SELECT * FROM classes";
        try (Connection con = DBConnection.getConnection();
             Statement st = con.createStatement();
             ResultSet rs = st.executeQuery(sql)) {
            while (rs.next()) {
                Classes c = new Classes();
                c.setId(rs.getInt("Id"));
                c.setClassName(rs.getString("className"));
                c.setDepartment(rs.getString("department"));
                c.setSemester(rs.getInt("semester"));
                c.setSection(rs.getString("section"));
                c.setTotalStudents(rs.getInt("totalStudents"));
                list.add(c);
            }

        } catch (SQLException e) {
            e.printStackTrace();
        }

        return list;
    }
    //update data method
    public void updateClasses(Classes c) {

        String sql = "UPDATE classes SET className=?, department=?, semester=?, section=?, totalStudents=? WHERE id=?";

        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setString(1, c.getClassName());
            ps.setString(2, c.getDepartment());
            ps.setInt(3, c.getSemester());
            ps.setString(4, c.getSection());
            ps.setInt(5, c.getTotalStudents());
            ps.setInt(6, c.getId());
            ps.executeUpdate(); 
        } catch (SQLException e) {
            e.printStackTrace();
        }
    }
    //delete data method
    public void deleteClasses(int id) {
        String sql = "DELETE FROM classes WHERE id=?";
        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {
            ps.setInt(1, id);
            ps.executeUpdate();

        } catch (SQLException e) {
            e.printStackTrace();
        }
    }
}