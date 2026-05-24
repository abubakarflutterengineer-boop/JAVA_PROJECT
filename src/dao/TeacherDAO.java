package dao;

import model.Teacher;
import DBConnection.DBConnection;
import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class TeacherDAO {
    //add data method
    public void addTeacher(Teacher t) {
        String sql = "INSERT INTO teacher(id, name, department, subject, phoneNumber, email, qualification, experience) VALUES (?, ?, ?, ?, ?, ?, ?, ?)";
        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {
            ps.setInt(1, t.getId());
            ps.setString(2, t.getName());
            ps.setString(3, t.getDepartment());
            ps.setString(4, t.getSubject());
            ps.setString(5, t.getPhoneNumber());
            ps.setString(6, t.getEmail());
            ps.setString(7, t.getQualification());
            ps.setString(8, t.getExperience());
            ps.executeUpdate();

        } catch (SQLException e) {
            e.printStackTrace();
        }
    }
    //show data method
    public List<Teacher> getAllTeachers() {

        List<Teacher> list = new ArrayList<>();

        String sql = "SELECT * FROM teacher";

        try (Connection con = DBConnection.getConnection();
             Statement st = con.createStatement();
             ResultSet rs = st.executeQuery(sql)) {

            while (rs.next()) {

                Teacher t = new Teacher();

                t.setId(rs.getInt("ID"));
                t.setName(rs.getString("name"));
                t.setDepartment(rs.getString("department"));
                t.setSubject(rs.getString("subject"));
                t.setPhoneNumber(rs.getString("phoneNumber"));
                t.setEmail(rs.getString("email"));
                t.setQualification(rs.getString("qualification"));
                t.setExperience(rs.getString("experience"));

                list.add(t);
            }

        } catch (SQLException e) {
            e.printStackTrace();
        }

        return list;
    }
    //update data method
    public void updateTeacher(Teacher t) {

        String sql = "UPDATE teacher SET name=?, department=?, subject=?, phoneNumber=?, email=?, qualification=?, experience=? WHERE id=?";

        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setString(1, t.getName());
            ps.setString(2, t.getDepartment());
            ps.setString(3, t.getSubject());
            ps.setString(4, t.getPhoneNumber());
            ps.setString(5, t.getEmail());
            ps.setString(6, t.getQualification());
            ps.setString(7, t.getExperience());
            ps.setInt(8, t.getId());

            ps.executeUpdate(); 

        } catch (SQLException e) {
            e.printStackTrace();
        }
    }
    //delete data method
    public void deleteTeacher(int id) {

        String sql = "DELETE FROM teacher WHERE id=?";

        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setInt(1, id);

            ps.executeUpdate();

        } catch (SQLException e) {
            e.printStackTrace();
        }
    }
}