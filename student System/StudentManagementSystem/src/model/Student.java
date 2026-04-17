package model;

public class Student {
    private int id;
    private String name, department, email;

    public Student(int id, String name, String department, String email) {
        this.id = id; this.name = name; this.department = department; this.email = email;
    }

    public int    getId()           { return id; }
    public String getName()         { return name; }
    public String getDepartment()   { return department; }
    public String getEmail()        { return email; }
    public void   setId(int id)             { this.id = id; }
    public void   setName(String n)         { this.name = n; }
    public void   setDepartment(String d)   { this.department = d; }
    public void   setEmail(String e)        { this.email = e; }

    @Override
    public String toString() {
        return String.format("Student{id=%d, name='%s', dept='%s', email='%s'}", id, name, department, email);
    }
}
