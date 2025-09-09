package ass;

import java.util.*;

//===== Base User class =====
class User {
 protected int id;
 protected String name;
 protected String email;
 protected String role; // Doctor or Patient

 public User(int id, String name, String email, String role) {
     this.id = id;
     this.name = name;
     this.email = email;
     this.role = role;
 }

 public void displayProfile() {
     System.out.println("User ID: " + id + ", Name: " + name + ", Role: " + role);
 }

 // Getters
 public int getId() { return id; }
 public String getName() { return name; }
 public String getEmail() { return email; }
 public String getRole() { return role; }
}

//===== Doctor class (Inheritance) =====
class Doctor extends User {
 private String specialization;
 private List<String> slots;
 private String licenseNo;

 public Doctor(int id, String name, String email, String specialization, String licenseNo) {
     super(id, name, email, "Doctor");
     this.specialization = specialization;
     this.licenseNo = licenseNo;
     this.slots = new ArrayList<>();
 }

 public void addSlot(String slot) {
     slots.add(slot);
 }

 // Method Overloading (bookSlot by exact slot or by index)
 public boolean bookSlot(String slot) {
     if (slots.contains(slot)) {
         slots.remove(slot);
         return true;
     }
     return false;
 }

 public boolean bookSlot(int index) {
     if (index >= 0 && index < slots.size()) {
         slots.remove(index);
         return true;
     }
     return false;
 }

 @Override
 public void displayProfile() {
     System.out.println("Doctor: " + name + " | Specialization: " + specialization + " | License: " + licenseNo);
 }

 public List<String> getSlots() { return slots; }
}

//===== Patient class =====
class Patient extends User {
 public Patient(int id, String name, String email) {
     super(id, name, email, "Patient");
 }

 @Override
 public void displayProfile() {
     System.out.println("Patient: " + name + " | Email: " + email);
 }
}

//===== Consultation class =====
class Consultation {
 private int consultId;
 private Doctor doctor;
 private Patient patient;
 private String dateTime;
 private String notes;
 private String status;

 public Consultation(int consultId, Doctor doctor, Patient patient, String dateTime) {
     this.consultId = consultId;
     this.doctor = doctor;
     this.patient = patient;
     this.dateTime = dateTime;
     this.status = "Scheduled";
 }

 public void startConsult() {
     this.status = "In Progress";
 }

 public void addDiagnosis(String notes) {
     this.notes = notes;
     this.status = "Completed";
 }

 public void displayConsultation() {
     System.out.println("Consult ID: " + consultId + ", Doctor: " + doctor.getName() +
             ", Patient: " + patient.getName() + ", DateTime: " + dateTime +
             ", Status: " + status + ", Notes: " + notes);
 }

 public int getConsultId() { return consultId; }
}

//===== Prescription class =====
class Prescription {
 private int rxId;
 private Consultation consultation;
 private String medicines;
 private String dosage;
 private String validity;

 public Prescription(int rxId, Consultation consultation, String medicines, String dosage, String validity) {
     this.rxId = rxId;
     this.consultation = consultation;
     this.medicines = medicines;
     this.dosage = dosage;
     this.validity = validity;
 }

 public void issuePrescription() {
     System.out.println("Prescription Issued [RxID: " + rxId + "]");
     System.out.println("Medicines: " + medicines + " | Dosage: " + dosage + " | Valid till: " + validity);
 }
}

//===== Main Class =====
public class Ass{
 public static void main(String[] args) {
     Scanner sc = new Scanner(System.in);

     // Register Doctors
     Doctor d1 = new Doctor(1, "Dr. Arjun", "arjun@hospital.com", "Cardiologist", "LIC123");
     d1.addSlot("10:00 AM");
     d1.addSlot("11:00 AM");
     d1.addSlot("2:00 PM");

     Doctor d2 = new Doctor(2, "Dr. Meera", "meera@hospital.com", "Dermatologist", "LIC456");
     d2.addSlot("9:30 AM");
     d2.addSlot("1:00 PM");

     // Register Patients
     Patient p1 = new Patient(101, "Ravi Kumar", "ravi@gmail.com");
     Patient p2 = new Patient(102, "Anita Sharma", "anita@gmail.com");

     // Display Profiles
     d1.displayProfile();
     d2.displayProfile();
     p1.displayProfile();
     p2.displayProfile();

     // Booking Consultation
     System.out.println("\nBooking consultation for Ravi with Dr. Arjun at 10:00 AM...");
     if (d1.bookSlot("10:00 AM")) {
         Consultation c1 = new Consultation(1001, d1, p1, "10:00 AM");
         c1.startConsult();
         c1.addDiagnosis("High BP - prescribed medication");
         c1.displayConsultation();

         Prescription rx1 = new Prescription(5001, c1, "Amlodipine", "5mg once daily", "30 days");
         rx1.issuePrescription();
     }

     System.out.println("\nBooking consultation for Anita with Dr. Meera at 1:00 PM...");
     if (d2.bookSlot("1:00 PM")) {
         Consultation c2 = new Consultation(1002, d2, p2, "1:00 PM");
         c2.startConsult();
         c2.addDiagnosis("Skin allergy - prescribed ointment");
         c2.displayConsultation();

         Prescription rx2 = new Prescription(5002, c2, "Hydrocortisone cream", "Apply twice daily", "14 days");
         rx2.issuePrescription();
     }

     sc.close();
 }
}
