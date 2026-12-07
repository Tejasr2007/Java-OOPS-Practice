
class Employee {
    int employeeId;
    String name;
    String department;

    Employee(int employeeId, String name, String department) {
        this.employeeId = employeeId;
        this.name = name;
        this.department = department;
    }

    void display() {
        System.out.println("Employee ID: " + employeeId);
        System.out.println("Name: " + name);
        System.out.println("Department: " + department);
    }
}

class TeachingStaff extends Employee {
    String subject;
    int teachingHours;

    TeachingStaff(int id, String name, String dept,
                  String subject, int hours) {
        super(id, name, dept);
        this.subject = subject;
        this.teachingHours = hours;
    }

    double calculateSalary() {
        return teachingHours * 500;
    }

    void display() {
        super.display();
        System.out.println("Subject: " + subject);
        System.out.println("Teaching Hours: " + teachingHours);
        System.out.println("Salary: " + calculateSalary());
    }
}

class NonTeachingStaff extends Employee {
    String jobRole;
    int workingHours;

    NonTeachingStaff(int id, String name, String dept,
                     String role, int hours) {
        super(id, name, dept);
        this.jobRole = role;
        this.workingHours = hours;
    }

    double calculateSalary() {
        return workingHours * 300;
    }

    void display() {
        super.display();
        System.out.println("Job Role: " + jobRole);
        System.out.println("Working Hours: " + workingHours);
        System.out.println("Salary: " + calculateSalary());
    }
}

public class Main {
    public static void main(String[] args) {
        TeachingStaff t = new TeachingStaff(
            101, "Ravi", "CSE", "Java", 40
        );

        NonTeachingStaff n = new NonTeachingStaff(
            102, "Sita", "Admin", "Clerk", 40
        );

        System.out.println("Teaching Staff");
        t.display();

        System.out.println();

        System.out.println("Non Teaching Staff");
        n.display();
    }
}
