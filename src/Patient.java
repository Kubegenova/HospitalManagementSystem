public class Patient extends Person implements Billable {
    private String diagnosis;
    private double outstandingBalance;

    public Patient() {
        super();
        this.diagnosis = "Not assigned";
        this.outstandingBalance = 0.0;
    }

    public Patient(String name, int age, String diagnosis, double initialBalance) {
        super(name, age);
        this.diagnosis = isValidText(diagnosis) ? diagnosis.trim() : "Not assigned";
        this.outstandingBalance = isValidNonNegativeAmount(initialBalance) ? initialBalance : 0.0;
    }

    private boolean isValidText(String text) {
        return text != null && !text.isBlank();
    }

    private boolean isValidNonNegativeAmount(double amount) {
        return Double.isFinite(amount) && amount >= 0.0;
    }

    private boolean isValidPositiveAmount(double amount) {
        return Double.isFinite(amount) && amount > 0.0;
    }

    public String getDiagnosis() {
        return diagnosis;
    }

    public boolean setDiagnosis(String diagnosis) {
        if (!isValidText(diagnosis)) {
            return false;
        }
        this.diagnosis = diagnosis.trim();
        return true;
    }

    public double getOutstandingBalance() {
        return outstandingBalance;
    }

    @Override
    public boolean addCharge(double amount) {
        if (!isValidPositiveAmount(amount)) {
            return false;
        }
        double updatedBalance = this.outstandingBalance + amount;
        if (!Double.isFinite(updatedBalance)) {
            return false;
        }
        this.outstandingBalance = updatedBalance;
        return true;
    }

    @Override
    public boolean payBill(double amount) {
        if (!isValidPositiveAmount(amount) || amount > this.outstandingBalance) {
            return false;
        }
        this.outstandingBalance -= amount;
        return true;
    }

    @Override
    public void displayInfo() {
        // Прямой доступ к protected полю id и доступ к private полям через геттеры
        System.out.println("Patient [ID=" + this.id +
                ", Name=" + getName() +
                ", Age=" + getAge() +
                ", Diagnosis=" + diagnosis +
                ", Balance=" + outstandingBalance + "]");
    }

    @Override
    public String toString() {
        return "Patient{ID=" + this.id +
                ", Name='" + getName() + '\'' +
                ", Age=" + getAge() +
                ", Diagnosis='" + diagnosis + '\'' +
                ", Balance=" + outstandingBalance + "}";
    }
}
