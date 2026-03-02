package Bai5;

public class Main {

    public static void main(String[] args) {

        EmergencyCaseQueue queue = new EmergencyCaseQueue();

        Patient p1 = new Patient("BN01", "Nguyễn A", 30);
        Patient p2 = new Patient("BN02", "Trần B", 25);

        EmergencyCase case1 = new EmergencyCase(p1);
        EmergencyCase case2 = new EmergencyCase(p2);

        queue.addCase(case1);
        queue.addCase(case2);

        EmergencyCase current = queue.getNextCase();

        current.addStep(new TreatmentStep("Đo huyết áp", "10:00"));
        current.addStep(new TreatmentStep("Tiêm thuốc giảm đau", "10:05"));
        current.addStep(new TreatmentStep("Theo dõi phản ứng", "10:10"));

        current.displaySteps();

        current.undoStep();

        current.displaySteps();
    }
}