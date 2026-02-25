package Model;

import java.util.Objects;

public class Employee {
    private final String id;
    private String name;
    private String role;
    private int shiftCount;

    public Employee(String id, String name, String role) {
        this.id = id;
        this.name = name;
        this.role = role;
        this.shiftCount = 0;
    }

    public String getId() { return id; }
    public String getName() { return name; }
    public String getRole() { return role; }
    public int getShiftCount() { return shiftCount; }

    public void incrementShift() {
        if (shiftCount < 5) shiftCount++;
    }

    public void decrementShift() {
        if (shiftCount > 0) shiftCount--;
    }

    public void resetShiftCount() {
        shiftCount = 0;
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (!(o instanceof Employee)) return false;
        Employee e = (Employee) o;
        return id.equals(e.id);
    }

    @Override
    public int hashCode() {
        return Objects.hash(id);
    }

    @Override
    public String toString() {
        return role + " " + id + " (Shifts: " + shiftCount + ")";
    }
}