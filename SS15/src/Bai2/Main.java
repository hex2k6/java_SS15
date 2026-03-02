package Bai2;

public class Main {
    public static void main(String[] args) {

        PatientQueue queue = new PatientQueue();

        queue.addPatient(new Patient("BN01", "Nguyễn Văn A", 25));
        queue.addPatient(new Patient("BN02", "Trần Thị B", 30));
        queue.addPatient(new Patient("BN03", "Lê Văn C", 40));

        System.out.println();
        queue.displayQueue();

        System.out.println("\nBệnh nhân tiếp theo:");
        System.out.println(queue.peekNextPatient());

        System.out.println("\nBác sĩ gọi khám:");
        queue.callNextPatient();

        System.out.println();
        queue.displayQueue();
    }
}