package OOP;

class Nurse extends Person implements MedicalStaff {
    private String ward;

    Nurse(String name, int age, String id, String ward) {
        super(name, age, id);
        this.ward = ward;
    }

    public void performDuty() {
        System.out.println("Nurse " + getName() + " is attending patients in " + ward + " ward.");
    }

    public void signIn() {
        System.out.println("Nurse " + getName() + " has signed in.");
    }
}
