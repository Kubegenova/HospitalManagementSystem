import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        // 1. Создание пациентов (оба типа конструкторов)
        Patient p1 = new Patient("Aigerim Nurlan", 24, "Flu", 5000.0);
        Patient p2 = new Patient("Timur Alimov", 35, "Hypertension", 12000.0);
        Patient p3 = new Patient(); // Конструктор без параметров
        p3.setName("Dana Serik");
        p3.setAge(29);
        p3.setDiagnosis("Allergy");
        p3.addCharge(3500.0);

        Patient[] patients = {p1, p2, p3};

        // 2. Создание врачей (оба типа конструкторов)
        Doctor d1 = new Doctor("Dr. Arman Kassymov", 42, "Cardiology", 850000.0);
        Doctor d2 = new Doctor("Dr. Elena Smirnova", 38, "Therapist", 650000.0);
        Doctor d3 = new Doctor(); // Конструктор без параметров
        d3.setName("Dr. Marat Omarov");
        d3.setAge(45);
        d3.setSpecialization("Neurology");
        d3.setSalary(900000.0);

        Doctor[] doctors = {d1, d2, d3};

        // 3. Общий массив Person для демонстрации полиморфизма (Шаг 9)
        Person[] people = {p1, p2, p3, d1, d2, d3};
        System.out.println("=== Polymorphism Demo (Person[] displayInfo) ===");
        for (Person person : people) {
            person.displayInfo();
        }
        System.out.println();

        // 4. Отделения (Агрегация)
        Department dep1 = new Department("Cardiology & Therapy", new Doctor[]{d1, d2});
        Department dep2 = new Department("Neurology", new Doctor[]{d3});
        Department[] departments = {dep1, dep2};

        // 5. Приемы (Ассоциация + Композиция)
        Appointment a1 = new Appointment(p1, d2, "2026-12-30", "10:00", "Room 101");
        Appointment a2 = new Appointment(p2, d1, "2026-12-30", "11:30", "Room 205");
        Appointment a3 = new Appointment(p3, d3, "2026-12-31", "14:00", "Room 302");
        Appointment[] appointments = {a1, a2, a3};

        // 6. Консольное меню (Шаг 8)
        Scanner scanner = new Scanner(System.in);
        boolean running = true;

        while (running) {
            printMenu();
            int choice = readInt(scanner, "Choose an option: ");

            switch (choice) {
                case 1:
                    System.out.println("\n--- All Patients ---");
                    for (Patient p : patients) {
                        p.displayInfo();
                    }
                    break;

                case 2:
                    System.out.println("\n--- All Doctors ---");
                    for (Doctor d : doctors) {
                        d.displayInfo();
                    }
                    break;

                case 3:
                    System.out.println("\n--- Departments ---");
                    for (Department dep : departments) {
                        dep.displayDepartmentInfo();
                    }
                    break;

                case 4:
                    System.out.println("\n--- Appointments ---");
                    for (Appointment app : appointments) {
                        app.displayAppointmentInfo();
                    }
                    break;

                case 5:
                    int searchId = readInt(scanner, "Enter Person ID to find: ");
                    Person found = findPersonById(people, searchId);
                    if (found != null) {
                        System.out.println("Found: " + found);
                    } else {
                        System.out.println("Error: Person with ID " + searchId + " not found.");
                    }
                    break;

                case 6:
                    int chargeId = readInt(scanner, "Enter Patient ID: ");
                    Patient patientToCharge = findPatientById(patients, chargeId);
                    if (patientToCharge == null) {
                        System.out.println("Error: Patient with ID " + chargeId + " not found.");
                        break;
                    }
                    double chargeAmount = readDouble(scanner, "Enter charge amount: ");
                    if (patientToCharge.addCharge(chargeAmount)) {
                        System.out.println("Success! New balance: " + patientToCharge.getOutstandingBalance());
                    } else {
                        System.out.println("Error: Invalid charge amount. Balance unchanged.");
                    }
                    break;

                case 7:
                    int payId = readInt(scanner, "Enter Patient ID: ");
                    Patient patientToPay = findPatientById(patients, payId);
                    if (patientToPay == null) {
                        System.out.println("Error: Patient with ID " + payId + " not found.");
                        break;
                    }
                    double payAmount = readDouble(scanner, "Enter payment amount: ");
                    if (patientToPay.payBill(payAmount)) {
                        System.out.println("Success! Remaining balance: " + patientToPay.getOutstandingBalance());
                    } else {
                        System.out.println("Error: Invalid payment or exceeds balance. Balance unchanged.");
                    }
                    break;

                case 8:
                    int docId = readInt(scanner, "Enter Doctor ID: ");
                    Doctor doctorToUpdate = findDoctorById(doctors, docId);
                    if (doctorToUpdate == null) {
                        System.out.println("Error: Doctor with ID " + docId + " not found.");
                        break;
                    }
                    System.out.print("Enter new specialization: ");
                    String newSpec = scanner.nextLine();
                    if (doctorToUpdate.setSpecialization(newSpec)) {
                        System.out.println("Success! Updated specialization: " + doctorToUpdate.getSpecialization());
                    } else {
                        System.out.println("Error: Specialization cannot be blank. Value unchanged.");
                    }
                    break;

                case 0:
                    System.out.println("Exiting Hospital Management System. Goodbye!");
                    running = false;
                    break;

                default:
                    System.out.println("Error: Invalid menu option. Please choose 0-8.");
            }
            System.out.println();
        }

        scanner.close();
    }

    private static void printMenu() {
        System.out.println("=== Hospital Management System ===");
        System.out.println("1 - Display all patients");
        System.out.println("2 - Display all doctors");
        System.out.println("3 - Display departments and their doctors");
        System.out.println("4 - Display appointments and their details");
        System.out.println("5 - Find a person by ID");
        System.out.println("6 - Add a patient charge");
        System.out.println("7 - Pay a patient bill");
        System.out.println("8 - Update a doctor's specialization");
        System.out.println("0 - Exit");
    }

    private static int readInt(Scanner scanner, String prompt) {
        while (true) {
            System.out.print(prompt);
            if (scanner.hasNextInt()) {
                int value = scanner.nextInt();
                scanner.nextLine(); // очистка переноса строки
                return value;
            } else {
                System.out.println("Error: Please enter a valid integer.");
                scanner.nextLine(); // сброс неверного ввода
            }
        }
    }

    private static double readDouble(Scanner scanner, String prompt) {
        while (true) {
            System.out.print(prompt);
            if (scanner.hasNextDouble()) {
                double value = scanner.nextDouble();
                scanner.nextLine();
                return value;
            } else {
                System.out.println("Error: Please enter a valid number.");
                scanner.nextLine();
            }
        }
    }

    private static Person findPersonById(Person[] people, int id) {
        for (Person p : people) {
            if (p != null && p.getId() == id) {
                return p;
            }
        }
        return null;
    }

    private static Patient findPatientById(Patient[] patients, int id) {
        for (Patient p : patients) {
            if (p != null && p.getId() == id) {
                return p;
            }
        }
        return null;
    }

    private static Doctor findDoctorById(Doctor[] doctors, int id) {
        for (Doctor d : doctors) {
            if (d != null && d.getId() == id) {
                return d;
            }
        }
        return null;
    }
}
