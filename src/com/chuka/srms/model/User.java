package com.chuka.srms.model;

public class User {
    public enum Role { ADMIN, STUDENT }

    private String username;
    private String passwordHash;
    private Role role;
    private String linkedStudentId; // only for STUDENT role (optional)

    public User(String username, String passwordHash, Role role, String linkedStudentId) {
        this.username = username;
        this.passwordHash = passwordHash;
        this.role = role;
        this.linkedStudentId = linkedStudentId;
    }

    public String getUsername()        { return username; }
    public String getPasswordHash()    { return passwordHash; }
    public Role getRole()              { return role; }
    public String getLinkedStudentId() { return linkedStudentId; }

    public void setUsername(String v)        { this.username = v; }
    public void setPasswordHash(String v)    { this.passwordHash = v; }
    public void setRole(Role v)              { this.role = v; }
    public void setLinkedStudentId(String v) { this.linkedStudentId = v; }

    @Override
    public String toString() {
        return String.join(",",
                username,
                passwordHash,
                role.name(),
                linkedStudentId == null ? "" : linkedStudentId);
    }

    public static User fromString(String line) {
        String[] p = line.split(",", -1);
        if (p.length != 4)
            throw new IllegalArgumentException("Invalid User data: " + line);
        return new User(p[0], p[1], Role.valueOf(p[2]),
                p[3].isEmpty() ? null : p[3]);
    }
}