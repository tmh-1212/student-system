package dao;

import exception.StudentException;
import model.Student;
import java.sql.*;
import java.util.*;
import java.util.logging.Logger;

public class StudentDAO {
    private static final Logger LOG = Logger.getLogger(StudentDAO.class.getName());

    public void addStudent(Student s) throws StudentException {
        String sql = "INSERT INTO students (id,name,department,email) VALUES (?,?,?,?)";
        try (PreparedStatement ps = DBConnection.getConnection().prepareStatement(sql)) {
            ps.setInt(1, s.getId()); ps.setString(2, s.getName());
            ps.setString(3, s.getDepartment()); ps.setString(4, s.getEmail());
            ps.executeUpdate();
        } catch (SQLIntegrityConstraintViolationException e) {
            throw new StudentException("Student ID " + s.getId() + " already exists.", e);
        } catch (SQLException e) {
            throw new StudentException("Failed to add student.", e);
        }
    }

    public void updateStudent(Student s) throws StudentException {
        String sql = "UPDATE students SET name=?,department=?,email=? WHERE id=?";
        try (PreparedStatement ps = DBConnection.getConnection().prepareStatement(sql)) {
            ps.setString(1, s.getName()); ps.setString(2, s.getDepartment());
            ps.setString(3, s.getEmail()); ps.setInt(4, s.getId());
            if (ps.executeUpdate() == 0) throw new StudentException("Student ID " + s.getId() + " not found.");
        } catch (StudentException e) { throw e; }
        catch (SQLException e) { throw new StudentException("Failed to update student.", e); }
    }

    public void deleteStudent(int id) throws StudentException {
        String sql = "DELETE FROM students WHERE id=?";
        try (PreparedStatement ps = DBConnection.getConnection().prepareStatement(sql)) {
            ps.setInt(1, id);
            if (ps.executeUpdate() == 0) throw new StudentException("Student ID " + id + " not found.");
        } catch (StudentException e) { throw e; }
        catch (SQLException e) { throw new StudentException("Failed to delete student.", e); }
    }

    public List<Student> getAllStudents() throws StudentException {
        try (Statement st = DBConnection.getConnection().createStatement();
             ResultSet rs = st.executeQuery("SELECT * FROM students ORDER BY id")) {
            return collect(rs);
        } catch (SQLException e) { throw new StudentException("Failed to load students.", e); }
    }

    public List<Student> getStudentsPaged(int offset, int limit) throws StudentException {
        String sql = "SELECT * FROM students ORDER BY id LIMIT ? OFFSET ?";
        try (PreparedStatement ps = DBConnection.getConnection().prepareStatement(sql)) {
            ps.setInt(1, limit); ps.setInt(2, offset);
            return collect(ps.executeQuery());
        } catch (SQLException e) { throw new StudentException("Failed to load students.", e); }
    }

    public int countStudents() throws StudentException {
        try (Statement st = DBConnection.getConnection().createStatement();
             ResultSet rs = st.executeQuery("SELECT COUNT(*) FROM students")) {
            return rs.next() ? rs.getInt(1) : 0;
        } catch (SQLException e) { throw new StudentException("Failed to count students.", e); }
    }

    public List<Student> searchStudents(String query) throws StudentException {
        try {
            int id = Integer.parseInt(query.trim());
            try (PreparedStatement ps = DBConnection.getConnection()
                    .prepareStatement("SELECT * FROM students WHERE id=?")) {
                ps.setInt(1, id); return collect(ps.executeQuery());
            }
        } catch (NumberFormatException ignored) {
        } catch (SQLException e) { throw new StudentException("Search failed.", e); }

        try (PreparedStatement ps = DBConnection.getConnection()
                .prepareStatement("SELECT * FROM students WHERE LOWER(name) LIKE ?")) {
            ps.setString(1, "%" + query.trim().toLowerCase() + "%");
            return collect(ps.executeQuery());
        } catch (SQLException e) { throw new StudentException("Search failed.", e); }
    }

    private List<Student> collect(ResultSet rs) throws SQLException {
        List<Student> list = new ArrayList<>();
        while (rs.next())
            list.add(new Student(rs.getInt("id"), rs.getString("name"),
                    rs.getString("department"), rs.getString("email")));
        return list;
    }
}
