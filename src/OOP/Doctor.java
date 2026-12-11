package OOP;

public class Doctor extends Person implements MedicalStaff{

    private String specialization;
    private int yearsOfExperience;

    Doctor(String name, int age, String doctorId, String specialization, int yearsOfExperience){
        super(name, age, doctorId);
        this.specialization = specialization;
        this.yearsOfExperience = yearsOfExperience;
    }

    public void performDuty(){
        System.out.println("Dr." + getName() + " is examining patients.");
    }

    public void signIn(){
        System.out.println("Dr." + getName() + " signed in.");
    }

    public String getSpecialization(){
        return specialization;
        }
        public int getYearsOfExperience(){
        return yearsOfExperience;
        }

        public void setYearsOfExperience(int yearsOfExperience){
        if(yearsOfExperience < 0 || yearsOfExperience > 50){
            System.out.println("Invalid years of experience");
            return;
        }
        this.yearsOfExperience = yearsOfExperience;
        }

        void introduce(){
            System.out.println("Dr." + getName() + " specializes in " + specialization + " with " + yearsOfExperience + " years of experience");
        }

}
