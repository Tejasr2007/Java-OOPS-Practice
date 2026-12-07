
class Person {
    int id;
    String name;

    Person(int id, String name) {
        this.id = id;
        this.name = name;
    }
}

class Doctor extends Person {
    String specialization;

    Doctor(int id, String name, String specialization) {
        super(id, name);
        this.specialization = specialization;
    }
}

class Patient extends Person {
    int age;

    Patient(int id, String name, int age) {
        super(id, name);
        this.age = age;
    }
}

class Appointment {
    Doctor doctor;
    Patient patient;
    String date;
    double fee;
    String slot;
    static java.util.ArrayList<String> bookedSlots =
        new java.util.ArrayList<>();

    Appointment(Doctor doctor, Patient patient,
                String date, String slot, double fee) {
        this.doctor = doctor;
        this.patient = patient;
        this.date = date;
        this.slot = slot;
        this.fee = fee;
    }

    void bookAppointment() {
        String key = doctor.id + "-" + date + "-" + slot;

        if (!bookedSlots.contains(key)) {
            bookedSlots.add(key);
            System.out.println("Appointment booked successfully");
            displayDetails();
        } else {
            System.out.println("Appointment slot is unavailable");
        }
    }

    void displayDetails() {
        System.out.println("Doctor: " + doctor.name);
        System.out.println("Specialization: " + doctor.specialization);
        System.out.println("Patient: " + patient.name);
        System.out.println("Patient Age: " + patient.age);
        System.out.println("Date: " + date);
        System.out.println("Slot: " + slot);
        System.out.println("Consultation Fee: " + fee);
    }
}

public class Main3 {
    public static void main(String[] args) {
        Doctor d = new Doctor(101, "Ravi", "Cardiologist");
        Patient p1 = new Patient(1, "Teju", 20);
        Patient p2 = new Patient(2, "Chandu", 21);

        Appointment a1 = new Appointment(
            d, p1, "10-12-2026", "10 AM", 500
        );

        Appointment a2 = new Appointment(
            d, p2, "10-12-2026", "10 AM", 500
        );

        a1.bookAppointment();
        System.out.println();
        a2.bookAppointment();
    }
}
