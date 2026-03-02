package Bai3;
import java.util.Stack;

public class MedicationProcessChecker {

    private Stack<String> stack;

    public MedicationProcessChecker() {
        stack = new Stack<>();
    }

    public boolean checkProcess(String[] actions) {

        reset();

        for (int i = 0; i < actions.length; i++) {

            String action = actions[i];

            if (action.equalsIgnoreCase("PUSH")) {
                stack.push("Medication");
                System.out.println("Bước " + (i + 1) + ": PUSH - Phát thuốc");
            }

            else if (action.equalsIgnoreCase("POP")) {

                if (stack.isEmpty()) {
                    System.out.println("Lỗi tại bước " + (i + 1) +
                            ": POP khi chưa có thuốc để hoàn tất");
                    return false;
                }

                stack.pop();
                System.out.println("Bước " + (i + 1) + ": POP - Hoàn tất phát thuốc");
            }

            else {
                System.out.println("Hành động không hợp lệ tại bước " + (i + 1));
                return false;
            }
        }

        if (!stack.isEmpty()) {
            System.out.println("Ca trực kết thúc nhưng vẫn còn "
                    + stack.size() + " thuốc chưa hoàn tất");
            return false;
        }

        System.out.println("Quy trình hợp lệ");
        return true;
    }

    public void reset() {
        stack.clear();
    }
}