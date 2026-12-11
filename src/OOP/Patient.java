package OOP;

class Patient extends Person {

    private String bloodType;

    Patient(String name, int age, String patientId, String bloodType) {

        super(name, age,  patientId);
        this.bloodType = bloodType;
    }

    public String getBloodType() {
        return bloodType;
    }


    public void setBloodType(String bloodType) {
        if (!bloodType.equals("A+") && !bloodType.equals("A-") &&
                !bloodType.equals("B+") && !bloodType.equals("B-") &&
                !bloodType.equals("O+") && !bloodType.equals("O-") &&
                !bloodType.equals("AB+") && !bloodType.equals("AB-")) {
            System.out.println("Invalid blood type!"); // guard
            return;                                     // stop here
        }
        this.bloodType = bloodType; // only runs if valid
    }

    void checkIn() {
        System.out.println("Patient " + getName() + " with ID " + getID() + " has checked in.");
    }
}