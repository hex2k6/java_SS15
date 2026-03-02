package Bai1;

public class Main {
    public static void main(String[] args) {

        MedicalRecordHistory history = new MedicalRecordHistory();

        history.addEdit(new EditAction("Cập nhật triệu chứng sốt", "10:00"));
        history.addEdit(new EditAction("Thêm kết quả xét nghiệm máu", "10:30"));
        history.addEdit(new EditAction("Chỉnh sửa liều thuốc", "11:00"));

        System.out.println();
        history.displayHistory();

        System.out.println("\nChỉnh sửa gần nhất:");
        System.out.println(history.getLatestEdit());

        System.out.println("\nThực hiện Undo:");
        history.undoEdit();

        System.out.println();
        history.displayHistory();
    }
}
