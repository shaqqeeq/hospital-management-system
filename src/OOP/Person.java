package OOP;

public abstract class Person {

    private String name;
    private int age;
    private String ID;

    Person(String name, int age, String ID){
        this.name = name;
        this.age = age;
        this.ID = ID;
    }

    public String getName(){
        return name;
    }

    public int getAge(){
        return age;
    }

    public String getID(){
        return ID;
    }

    void displayInfo(){
        System.out.println("Name: " + name);
        System.out.println("Age: " + age);
        System.out.println("ID: " + ID);
    }
}
