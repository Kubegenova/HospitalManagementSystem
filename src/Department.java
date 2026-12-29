public class Department {
    private String name;
    private Doctor[] doctors; // Агрегация: врачи создаются снаружи

    public Department(String name, Doctor[] doctors) {
        this.name = (name != null && !name.isBlank()) ? name.trim() : "Not assigned";
        this.doctors = (doctors != null) ? doctors : new Doctor[0];
    }

    public String getName() {
        return name;
    }

    public Doctor[] getDoctors() {
        return doctors;
    }

    public void displayDepartmentInfo() {
        System.out.println("=== Department: " + name + " ===");
        if (doctors.length == 0) {
            System.out.println("  No doctors assigned.");
            return;
        }
        for (Doctor doctor : doctors) {
            if (doctor != null) {
                // Вызов package-private метода из класса Doctor
                System.out.println("  - " + doctor.getDepartmentTag());
            }
        }
    }
}
