public class Appointment {
    private Patient patient; // Ассоциация
    private Doctor doctor;   // Ассоциация
    private final AppointmentDetails details; // Композиция

    public Appointment(Patient patient, Doctor doctor, String date, String time, String room) {
        this.patient = patient;
        this.doctor = doctor;
        // Объект создается внутри Appointment и принадлежит только ему
        this.details = new AppointmentDetails(date, time, room);
    }

    public Patient getPatient() {
        return patient;
    }

    public Doctor getDoctor() {
        return doctor;
    }

    public AppointmentDetails getDetails() {
        return details;
    }

    public void displayAppointmentInfo() {
        System.out.println("--- Appointment ---");
        System.out.println("  Patient: " + (patient != null ? patient.getName() + " (ID: " + patient.getId() + ", Diagnosis: " + patient.getDiagnosis() + ")" : "None"));
        System.out.println("  Doctor:  " + (doctor != null ? doctor.getName() + " (ID: " + doctor.getId() + ", Specialization: " + doctor.getSpecialization() + ")" : "None"));
        System.out.println("  Details: " + details);
    }
}
