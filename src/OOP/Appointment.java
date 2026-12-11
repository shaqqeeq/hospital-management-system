package OOP;

public class Appointment {

    private Patient patient;
    private Doctor doctor;
    private String date;
    private String reason;

    Appointment(Patient patient, Doctor doctor, String date, String reason) {
        this.patient = patient;
        this.doctor = doctor;
        this.date = date;
        this.reason = reason;
    }

    public Patient getPatient() { return patient; }
    public Doctor getDoctor()   { return doctor;  }
    public String getDate()     { return date;    }
    public String getReason()   { return reason;  }

    void displayAppointment() {
        System.out.println("--- Appointment ---");
        System.out.println("Patient : " + patient.getName());
        System.out.println("Doctor  : Dr." + doctor.getName());
        System.out.println("Date    : " + date);
        System.out.println("Reason  : " + reason);
    }
}