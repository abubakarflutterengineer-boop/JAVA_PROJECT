package dao;

import model.Admission;
import DBConnection.DBConnection;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class AdmissionDAO {
    //add data method
    public void addStudent(Admission a) {
        String sql = "INSERT INTO admission(rollNo, name, fatherName, department, program, session) VALUES (?, ?, ?, ?, ?, ?)";

        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setInt(1, a.getRollNo());
            ps.setString(2, a.getName());
            ps.setString(3, a.getFatherName());
            ps.setString(4, a.getDepartment());
            ps.setString(5, a.getProgram());
            ps.setString(6, a.getSession());

            ps.executeUpdate();

        } catch (SQLException e) {
            e.printStackTrace();
        }
    }
    //show data method
    public List<Admission> getAllStudents() {

        List<Admission> list = new ArrayList<>();

        String sql = "SELECT * FROM admission";

        try (Connection con = DBConnection.getConnection();
             Statement st = con.createStatement();
             ResultSet rs = st.executeQuery(sql)) {
            while (rs.next()) {
                Admission a = new Admission();
                a.setRollNo(rs.getInt("rollNo"));
                a.setName(rs.getString("name"));
                a.setFatherName(rs.getString("fatherName"));
                a.setDepartment(rs.getString("department"));
                a.setProgram(rs.getString("program"));
                a.setSession(rs.getString("session"));

                list.add(a);
            }

        } catch (SQLException e) {
            e.printStackTrace();
        }

        return list;
    }
    //update data method
    public void updateStudent(Admission a) {
        String sql = "UPDATE admission SET name=?, fatherName=?, department=?, program=?, session=? WHERE rollNo=?";
        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {
            ps.setString(1, a.getName());
            ps.setString(2, a.getFatherName());
            ps.setString(3, a.getDepartment());
            ps.setString(4, a.getProgram());
            ps.setString(5, a.getSession());
            ps.setInt(6, a.getRollNo());

            ps.executeUpdate(); 

        } catch (SQLException e) {
            e.printStackTrace();
        }
    }
    //delete data method
    public void deleteStudent(int rollNo) {

        String sql = "DELETE FROM admission WHERE rollNo=?";

        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {
            ps.setInt(1, rollNo);
            ps.executeUpdate(); 
        } catch (SQLException e) {
            e.printStackTrace();
        }
    }
}