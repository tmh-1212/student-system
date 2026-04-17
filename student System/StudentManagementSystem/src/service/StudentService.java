package service;

import dao.StudentDAO;
import exception.StudentException;
import model.Student;
import java.util.List;
import java.util.regex.Pattern;

public class StudentService {
    private static final Pattern EMAIL =
        Pattern.compile("^[\\w._%+\\-]+@[\\w.\\-]+\\.[a-zA-Z]{2,}$");
    private final StudentDAO dao = new StudentDAO();

    public void addStudent(Student s)    throws StudentException { validate(s); dao.addStudent(s); }
    public void updateStudent(Student s) throws StudentException { validate(s); dao.updateStudent(s); }
    public void deleteStudent(int id)    throws StudentException {
        if (id <= 0) throw new StudentException("ID must be a positive integer.");
        dao.deleteStudent(id);
    }

    public List<Student> getAllStudents()                    throws StudentException { return dao.getAllStudents(); }
    public List<Student> getStudentsPaged(int page, int ps) throws StudentException {
        return dao.getStudentsPaged((Math.max(1, page) - 1) * ps, ps);
    }
    public int getTotalCount() throws StudentException { return dao.countStudents(); }
    public List<Student> search(String q) throws StudentException {
        return (q == null || q.isBlank()) ? dao.getAllStudents() : dao.searchStudents(q);
    }

    private void validate(Student s) throws StudentException {
        if (s.getId() <= 0)                           throw new StudentException("ID must be a positive integer.");
        if (s.getName() == null || s.getName().isBlank())         throw new StudentException("Name is required.");
        if (s.getDepartment() == null || s.getDepartment().isBlank()) throw new StudentException("Department is required.");
        if (s.getEmail() == null || s.getEmail().isBlank())       throw new StudentException("Email is required.");
        if (!EMAIL.matcher(s.getEmail()).matches())                throw new StudentException("Invalid email address.");
    }
}
