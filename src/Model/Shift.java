package Model;

import java.util.*;

public class Shift {
    private String date;
    private Set<Employee> employees;

    public Shift(String date) {
        this.date = date;
        this.employees = new LinkedHashSet<>();
    }

    public boolean addEmployee(Employee e) {
        return employees.add(e);
    }

    public Set<Employee> getEmployees() {
        return employees;
    }

    public String getDate() {
        return date;
    }

    @Override
    public String toString() {
        return date + " -> " + employees;
    }
}