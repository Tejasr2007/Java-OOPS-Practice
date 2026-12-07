
abstract class Attendance {

    abstract double calculateWorkingHours();

    void displayAttendance() {
        System.out.println("Working Hours: " +
                           calculateWorkingHours());
    }
}

class OfficeAttendance extends Attendance {
    double loginTime;
    double logoutTime;

    OfficeAttendance(double login, double logout) {
        loginTime = login;
        logoutTime = logout;
    }

    double calculateWorkingHours() {
        return logoutTime - loginTime;
    }
}

class RemoteAttendance extends Attendance {
    double morningHours;
    double eveningHours;

    RemoteAttendance(double morning, double evening) {
        morningHours = morning;
        eveningHours = evening;
    }

    double calculateWorkingHours() {
        return morningHours + eveningHours;
    }
}

public class Main1 {
    public static void main(String[] args) {
        OfficeAttendance o = new OfficeAttendance(9, 17);
        RemoteAttendance r = new RemoteAttendance(4, 3);

        System.out.println("Office Attendance");
        o.displayAttendance();

        System.out.println("Remote Attendance");
        r.displayAttendance();
    }
}
