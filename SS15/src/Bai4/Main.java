package Bai4;

public class Main {
    public static void main(String[] args) {

        EmergencyQueue queue = new EmergencyQueue();

        queue.addPatient(new EmergencyPatient("BN01", "Nguyễn A", 2));
        queue.addPatient(new EmergencyPatient("BN02", "Trần B", 1));
        queue.addPatient(new EmergencyPatient("BN03", "Lê C", 2));
        queue.addPatient(new EmergencyPatient("BN04", "Phạm D", 1));

        while (true) {
            EmergencyPatient p = queue.callNextPatient();
            if (p == null) break;
        }
    }
}
