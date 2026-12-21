package com.chuka.srms.model;

import java.util.Objects;

public class Tutor {
    private String tutorId, firstName, lastName, department;

    public Tutor(String tutorId, String firstName, String lastName, String department) {
        this.tutorId = tutorId;
        this.firstName = firstName;
        this.lastName = lastName;
        this.department = department;
    }

    public String getTutorId()    { return tutorId; }
    public String getFirstName()  { return firstName; }
    public String getLastName()   { return lastName; }
    public String getDepartment() { return department; }

    public void setTutorId(String v)    { this.tutorId = v; }
    public void setFirstName(String v)  { this.firstName = v; }
    public void setLastName(String v)   { this.lastName = v; }
    public void setDepartment(String v) { this.department = v; }

    @Override
    public String toString() {
        return String.join(",", tutorId, firstName, lastName, department);
    }

    public static Tutor fromString(String line) {
        String[] parts = line.split(",");
        if (parts.length != 4)
            throw new IllegalArgumentException("Invalid Tutor data format: " + line);
        return new Tutor(parts[0], parts[1], parts[2], parts[3]);
    }

    @Override
    public boolean equals(Object o) {
        return o instanceof Tutor && tutorId.equals(((Tutor) o).tutorId);
    }

    @Override
    public int hashCode() {
        return Objects.hash(tutorId);
    }
}