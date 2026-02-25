package Service;

import  Model.Employee;
import Model.Shift;

import java.util.*;

public class ShiftManager {

    private List<Employee> roster = new ArrayList<>();
    private Map<String, Shift> weeklySchedule = new LinkedHashMap<>();
    private static final int MAX_SHIFTS = 5;

    private static final List<String> WEEK = Arrays.asList(
            "Monday","Tuesday","Wednesday",
            "Thursday","Friday","Saturday","Sunday"
    );

    private Map<String, Integer> roleRequirement = new HashMap<>();

    public ShiftManager() {
        roleRequirement.put("Supervisor", 2);
        roleRequirement.put("Receptionist", 1);
        roleRequirement.put("Nurse", 1);
    }


    public void addEmployee(Employee e) {
        if (roster.contains(e)) {
            System.out.println("Employee ID already exists!");
            return;
        }
        roster.add(e);
    }

    public void deleteEmployee(String id) {
        Employee found = searchEmployee(id);
        if (found == null) {
            System.out.println("Employee not found.");
            return;
        }

        roster.remove(found);

        for (Shift shift : weeklySchedule.values()) {
            if (shift.getEmployees().remove(found)) {
                found.decrementShift();
            }
        }
    }

    public Employee searchEmployee(String id) {
        for (Employee e : roster) {
            if (e.getId().equals(id))
                return e;
        }
        return null;
    }

    public void viewShifts(String date) {
        Shift shift = weeklySchedule.get(date);
        if (shift != null)
            System.out.println(shift);
        else
            System.out.println("No shift found for date.");
    }


    public void autoAssignShifts() {

        if (roster.isEmpty()) {
            System.out.println("No employees available.");
            return;
        }

        weeklySchedule.clear();
        roster.forEach(e -> {
            while (e.getShiftCount() > 0)
                e.decrementShift();
        });

        Map<String, Queue<Employee>> roleQueues = new HashMap<>();

        for (String role : roleRequirement.keySet()) {
            Queue<Employee> q = new LinkedList<>();
            for (Employee e : roster) {
                if (e.getRole().equals(role))
                    q.offer(e);
            }
            if (q.size() < roleRequirement.get(role)) {
                System.out.println("Insufficient employees for role: " + role);
                return;
            }
            roleQueues.put(role, q);
        }

        for (String day : WEEK) {
            Shift shift = new Shift(day);

            for (String role : roleRequirement.keySet()) {
                int needed = roleRequirement.get(role);
                Queue<Employee> queue = roleQueues.get(role);

                int assigned = 0;
                int size = queue.size();

                while (assigned < needed && size-- > 0) {
                    Employee e = queue.poll();

                    if (e.getShiftCount() < MAX_SHIFTS) {
                        shift.addEmployee(e);
                        e.incrementShift();
                        assigned++;
                    }

                    queue.offer(e);
                }

                if (assigned < needed) {
                    System.out.println( "Constraint violation. Rebalancing failed.");
                    return;
                }
            }

            weeklySchedule.put(day, shift);
        }

        System.out.println(" Weekly schedule generated successfully.\n");
        displayFullSchedule();
        displayShiftSummary();
    }

    private void displayFullSchedule() {
        for (Shift shift : weeklySchedule.values()) {
            System.out.println(shift);
        }
    }

    private void displayShiftSummary() {
        System.out.println("\nShift Count Summary:");
        for (Employee e : roster) {
            System.out.println(e.getId() + " -> " + e.getShiftCount());
        }
    }
}