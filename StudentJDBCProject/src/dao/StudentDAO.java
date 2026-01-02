package dao;

import db.DBConnection;
import model.Student;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class StudentDAO {

    public void createTable() {
        String sql = "CREATE TABLE IF NOT EXISTS Students (" +
                "id INT PRIMARY KEY, " +
                "name VARCHAR(100), " +
                "branch VARCHAR(50), " +
                "percentage DOUBLE, " +
                "year_of_passing INT, " +
                "semester INT)";
        try (Connection conn = DBConnection.getConnection();
             Statement stmt = conn.createStatement()) {
            if (conn != null) {
                stmt.execute(sql);
                System.out.println("Table 'Students' created successfully (if it didn't exist).");
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
    }

    public void insertStudent(Student student) {
        String sql = "INSERT INTO Students (id, name, branch, percentage, year_of_passing, semester) VALUES (?, ?, ?, ?, ?, ?)";
        try (Connection conn = DBConnection.getConnection();
             PreparedStatement pstmt = conn.prepareStatement(sql)) {
            if (conn != null) {
                pstmt.setInt(1, student.getId());
                pstmt.setString(2, student.getName());
                pstmt.setString(3, student.getBranch());
                pstmt.setDouble(4, student.getPercentage());
                pstmt.setInt(5, student.getYearOfPassing());
                pstmt.setInt(6, student.getSemester());
                
                int rowsAffected = pstmt.executeUpdate();
                System.out.println(rowsAffected + " record(s) inserted.");
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
    }

    public void updateCSEPercentage() {
        String sql = "UPDATE Students SET percentage = percentage + 5 WHERE branch = 'CSE'";
        try (Connection conn = DBConnection.getConnection();
             Statement stmt = conn.createStatement()) {
            if (conn != null) {
                int rowsAffected = stmt.executeUpdate(sql);
                System.out.println(rowsAffected + " record(s) updated (CSE students percentage increased by 5%).");
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
    }

    public void deleteCivil2024() {
        String sql = "DELETE FROM Students WHERE branch = 'Civil' AND year_of_passing = 2024";
        try (Connection conn = DBConnection.getConnection();
             Statement stmt = conn.createStatement()) {
            if (conn != null) {
                int rowsAffected = stmt.executeUpdate(sql);
                System.out.println(rowsAffected + " record(s) deleted (Civil students passing in 2024).");
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
    }

    public List<Student> getECStudentsSem7() {
        List<Student> students = new ArrayList<>();
        String sql = "SELECT * FROM Students WHERE branch = 'EC' AND semester = 7";
        try (Connection conn = DBConnection.getConnection();
             Statement stmt = conn.createStatement();
             ResultSet rs = stmt.executeQuery(sql)) {
            
            if (conn != null) {
                while (rs.next()) {
                    Student s = new Student();
                    s.setId(rs.getInt("id"));
                    s.setName(rs.getString("name"));
                    s.setBranch(rs.getString("branch"));
                    s.setPercentage(rs.getDouble("percentage"));
                    s.setYearOfPassing(rs.getInt("year_of_passing"));
                    s.setSemester(rs.getInt("semester"));
                    students.add(s);
                }
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return students;
    }
}
