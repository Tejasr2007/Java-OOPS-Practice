
import java.util.ArrayList;

class Employee {
    int employeeId;
    String name;

    Employee(int employeeId, String name) {
        this.employeeId = employeeId;
        this.name = name;
    }
}

class Project {
    String projectName;
    int duration;
    String status;

    Project(String projectName, int duration, String status) {
        this.projectName = projectName;
        this.duration = duration;
        this.status = status;
    }
}

class Team {
    ArrayList<Employee> members = new ArrayList<>();

    void addEmployee(Employee employee) {
        for (Employee e : members) {
            if (e.employeeId == employee.employeeId) {
                System.out.println("Employee already allocated");
                return;
            }
        }

        members.add(employee);
        System.out.println(employee.name + " allocated successfully");
    }

    void displayTeam() {
        System.out.println("\nTeam Members:");

        for (Employee e : members) {
            System.out.println(e.employeeId + " " + e.name);
        }
    }
}

class ProjectManager extends Employee {
    Project project;
    Team team;

    ProjectManager(int id, String name, Project project) {
        super(id, name);
        this.project = project;
        team = new Team();
    }

    void allocateEmployee(Employee employee) {
        team.addEmployee(employee);
    }

    void displayReport() {
        System.out.println("\nProject Allocation Report");
        System.out.println("Manager: " + name);
        System.out.println("Project: " + project.projectName);
        System.out.println("Duration: " + project.duration + " months");
        System.out.println("Status: " + project.status);

        team.displayTeam();
    }
}

public class Main6 {
    public static void main(String[] args) {
        Project p = new Project("College Website", 6, "In Progress");

        ProjectManager manager = new ProjectManager(
            101, "Ravi", p
        );

        Employee e1 = new Employee(201, "Teju");
        Employee e2 = new Employee(202, "Chandu");
        Employee e3 = new Employee(203, "Mahi");

        manager.allocateEmployee(e1);
        manager.allocateEmployee(e2);
        manager.allocateEmployee(e3);
        manager.allocateEmployee(e1);

        manager.displayReport();
    }
}
