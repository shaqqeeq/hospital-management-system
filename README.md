# Hospital Management System (Java)

A console-based hospital management system built in Java to practise
object-oriented programming. It manages patients, doctors, nurses and
appointments in one `Hospital` object.

## Features
- Register patients and doctors
- Book and list appointments
- Validation on blood type and years of experience

## OOP concepts used
- **Inheritance:** `Doctor`, `Nurse` and `Patient` extend `Person`
- **Interface:** `MedicalStaff` is implemented by `Doctor` and `Nurse`
- **Encapsulation:** private fields with getters and validated setters
- **Composition:** `Hospital` holds lists of patients, doctors and
  appointments, and `Appointment` links a `Patient` to a `Doctor`

## Project structure
src/OOP/
Person.java, Patient.java, Doctor.java, Nurse.java,
MedicalStaff.java, Appointment.java, Hospital.java, Main.java

## How to run
cd src
javac OOP/*.java
java OOP.Main

## Planned next
- Rebuild as a REST API (Spring Boot) with a database