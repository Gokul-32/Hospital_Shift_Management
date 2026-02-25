import Model.Employee;
import Service.ShiftManager;

public class Main {
    public static void main(String[] args) {
        ShiftManager manager = new ShiftManager();
        manager.addEmployee(new Employee("S1","S","Supervisor"));
        manager.addEmployee(new Employee("S2","S2","Supervisor"));
        manager.addEmployee(new Employee("S3","S3","Supervisor"));
        manager.addEmployee(new Employee("R1","R1","Receptionist"));
        manager.addEmployee(new Employee("R2","R2","Receptionist"));
        manager.addEmployee(new Employee("N1","N1","Nurse"));
        manager.addEmployee(new Employee("N2","N2","Nurse"));
        manager.addEmployee(new Employee("N3","N3","Nurse"));
        manager.autoAssignShifts();
        System.out.println();
        manager.viewShifts("Monday");
    }
}