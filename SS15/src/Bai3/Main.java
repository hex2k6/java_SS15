package Bai3;

public class Main {
    public static void main(String[] args) {

        MedicationProcessChecker checker = new MedicationProcessChecker();

        String[] process1 = {"PUSH", "PUSH", "POP", "POP"};
        checker.checkProcess(process1);

        System.out.println();

        String[] process2 = {"POP", "PUSH"};
        checker.checkProcess(process2);

        System.out.println();

        String[] process3 = {"PUSH", "PUSH", "POP"};
        checker.checkProcess(process3);
    }
}