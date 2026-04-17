package model;

public class UserRole {
    public enum Role { ADMIN, VIEWER }

    private final String username;
    private final Role   role;

    public UserRole(String username, String roleStr) {
        this.username = username;
        this.role = "admin".equalsIgnoreCase(roleStr) ? Role.ADMIN : Role.VIEWER;
    }

    public String  getUsername() { return username; }
    public Role    getRole()     { return role; }
    public boolean isAdmin()     { return role == Role.ADMIN; }

    @Override
    public String toString() { return username + " (" + role + ")"; }
}
