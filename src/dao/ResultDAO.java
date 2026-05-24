package dao;

import model.Result;
import DBConnection.DBConnection;
import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class ResultDAO {
    //add result function goes from here
    public boolean addResult(Result r) {

        String sql = """
                INSERT INTO result( rollNo,name,examType, digitalLogicDesign,islamicStudy,principleOfManagement,objectOrientedProgramming,databaseSubject,expositoryWriting,fehmUlQuran
                )
                VALUES (?, ?, ?, ?, ?, ?, ?, ?, ?, ?)
                """;

        try (
                Connection con = DBConnection.getConnection();
                PreparedStatement ps = con.prepareStatement(sql)
        ) {
            ps.setInt(1, r.getRollNo());
            ps.setString(2, r.getName());
            ps.setString(3, r.getExamType());
            ps.setDouble(4, r.getDigitalLogicDesign());
            ps.setDouble(5, r.getIslamicStudy());
            ps.setDouble(6, r.getPrincipleOfManagement());
            ps.setDouble(7, r.getObjectOrientedProgramming());
            ps.setDouble(8, r.getDatabaseSubject());
            ps.setDouble(9, r.getExpositoryWriting());
            ps.setDouble(10, r.getFehmUlQuran());
            int rows = ps.executeUpdate();
            return rows > 0;

        } catch (SQLException e) {

            System.out.println("Error Adding Result:");
            e.printStackTrace();

            return false;
        }
    }
    //get result of all students
    public List<Result> getAllResults() {

        List<Result> list = new ArrayList<>();

        String sql = """
                SELECT
                    rollNo,
                    name,
                    examType,
                    digitalLogicDesign,
                    islamicStudy,
                    principleOfManagement,
                    objectOrientedProgramming,
                    databaseSubject,
                    expositoryWriting,
                    fehmUlQuran
                FROM result
                ORDER BY rollNo ASC
                """;

        try (
                Connection con = DBConnection.getConnection();
                PreparedStatement ps = con.prepareStatement(sql);
                ResultSet rs = ps.executeQuery()
        ) {
            while (rs.next()) {

                Result r = new Result();

                r.setRollNo(rs.getInt("rollNo"));
                r.setName(rs.getString("name"));
                r.setExamType(rs.getString("examType"));
                r.setDigitalLogicDesign(rs.getDouble("digitalLogicDesign") );
                r.setIslamicStudy(rs.getDouble("islamicStudy")  );
                r.setPrincipleOfManagement( rs.getDouble("principleOfManagement")  );
                r.setObjectOrientedProgramming(  rs.getDouble("objectOrientedProgramming") );
                r.setDatabaseSubject(rs.getDouble("databaseSubject"));
                r.setExpositoryWriting(rs.getDouble("expositoryWriting"));
                r.setFehmUlQuran(rs.getDouble("fehmUlQuran"));
                list.add(r);
            }

        } catch (SQLException e) {
            System.out.println("Error Loading Results:");
            e.printStackTrace();
        }
        return list;
    }
    //update result here
    public boolean updateResult(Result r) {
        String sql = """
                UPDATE result
                SET
                    name = ?,
                    examType = ?,
                    digitalLogicDesign = ?,
                    islamicStudy = ?,
                    principleOfManagement = ?,
                    objectOrientedProgramming = ?,
                    databaseSubject = ?,
                    expositoryWriting = ?,
                    fehmUlQuran = ?
                WHERE rollNo = ?
                """;

        try (
                Connection con = DBConnection.getConnection();
                PreparedStatement ps = con.prepareStatement(sql)
        ) {

            ps.setString(1, r.getName());
            ps.setString(2, r.getExamType());
            ps.setDouble(3, r.getDigitalLogicDesign());
            ps.setDouble(4, r.getIslamicStudy());
            ps.setDouble(5, r.getPrincipleOfManagement());
            ps.setDouble(6, r.getObjectOrientedProgramming());
            ps.setDouble(7, r.getDatabaseSubject());
            ps.setDouble(8, r.getExpositoryWriting());
            ps.setDouble(9, r.getFehmUlQuran());
            ps.setInt(10, r.getRollNo());
            int rows = ps.executeUpdate();
            return rows > 0;
        } catch (SQLException e) {
            System.out.println("Error Updating Result:");
            e.printStackTrace();

            return false;
        }
    }
    //delete result goes from here
    public boolean deleteResult(int rollNo) {
        String sql = "DELETE FROM result WHERE rollNo = ?";
        try (
                Connection con = DBConnection.getConnection();
                PreparedStatement ps = con.prepareStatement(sql)
        ) {
            ps.setInt(1, rollNo);
            int rows = ps.executeUpdate();
            return rows > 0;
        } catch (SQLException e) {

            System.out.println("Error Deleting Result:");
            e.printStackTrace();

            return false;
        }
    }
}