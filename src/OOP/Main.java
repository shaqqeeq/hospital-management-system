package OOP;

public class Main {
    public static void main(String[] args) {

        Hospital hospital = new Hospital("ICMS");

        Patient p1 = new Patient("Arman", 20, "P001", "B+");
        Patient p2 = new Patient("Shaqeeq", 21, "P002", "B+");

        System.out.println();

        Doctor d1 = new Doctor("Alex", 32, "D01", "Orthopedics", 12);
        Doctor d2 = new Doctor("Jack", 32, "D02", "Dentist", 8);

        System.out.println();

        hospital.addPatient(p1);
        hospital.addPatient(p2);

        System.out.println();

        hospital.addDoctor(d1);
        hospital.addDoctor(d2);

        Appointment apt1 = new Appointment(p1, d1, "20-03-2026", "Knee pain");
        Appointment apt2 = new Appointment(p2, d2, "21-03-2026", "Chest pain");

        hospital.addAppointment(apt1);
        hospital.addAppointment(apt2);

        System.out.println();

        System.out.println();
        hospital.showAllPatients();
        hospital.showAllDoctors();
        hospital.showAllAppointments();
    }
}