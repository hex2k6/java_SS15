package Bai2;

import java.util.LinkedList;
import java.util.Queue;

public class PatientQueue {

    private Queue<Patient> queue;

    public PatientQueue() {
        queue = new LinkedList<>();
    }

    public void addPatient(Patient p) {
        queue.offer(p);
        System.out.println("Đã thêm bệnh nhân: " + p.getMane());
    }

    public Patient callNextPatient() {
        if (queue.isEmpty()) {
            System.out.println("Không có bệnh nhân nào trong hàng đợi.");
            return null;
        }
        Patient next = queue.poll();
        System.out.println("Đang gọi bệnh nhân: " + next.getMane());
        return next;
    }

    public Patient peekNextPatient() {
        if (queue.isEmpty()) {
            System.out.println("Hàng đợi đang trống.");
            return null;
        }
        return queue.peek();
    }

    public boolean isEmpty() {
        return queue.isEmpty();
    }

    public void displayQueue() {
        if (queue.isEmpty()) {
            System.out.println("Không có bệnh nhân nào đang chờ.");
            return;
        }

        System.out.println("=== DANH SÁCH BỆNH NHÂN ĐANG CHỜ ===");
        for (Patient p : queue) {
            System.out.println(p);
        }
    }
}