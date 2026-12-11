package OOP;
import java.util.ArrayList;

public class Hospital {

    private String name;
    private ArrayList<Patient> patients;
    private ArrayList<Doctor> doctors;
    private ArrayList<Appointment> appointments;

    Hospital(String name) {
        this.name = name;
        this.patients = new ArrayList<>();
        this.doctors = new ArrayList<>();
        this.appointments = new ArrayList<>();
    }

    public void addPatient(Patient p) {
        patients.add(p);
        System.out.println("Patient " + p.getName() + " added.");
    }

    public void addDoctor(Doctor d) {
        doctors.add(d);
        System.out.println("Dr." + d.getName() + " added.");
    }

    public void addAppointment(Appointment a) {
        appointments.add(a);
        System.out.println("Appointment booked for " + a.getPatient().getName());
    }

    public void showAllPatients() {
        System.out.println("--- All Patients ---");
        for (Patient p : patients) {
            p.displayInfo();
            System.out.println();
        }
    }

    public void showAllDoctors() {
        System.out.println("--- All Doctors ---");
        for (Doctor d : doctors) {
            d.displayInfo();
            System.out.println();
        }
    }

    public void showAllAppointments() {
        System.out.println("--- All Appointments ---");
        for (Appointment a : appointments) {
            a.displayAppointment();
            System.out.println();
        }
    }
}
