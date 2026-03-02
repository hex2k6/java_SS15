package Bai2;

public class Patient {
    private String id;
    private String mane;
    private int age;

    public Patient(String id, String mane, int age) {
        this.id = id;
        this.mane = mane;
        this.age = age;
    }

    public String getId() {
        return id;
    }

    public String getMane() {
        return mane;
    }

    public int getAge() {
        return age;
    }

    public void setId(String id) {
        this.id = id;
    }

    public void setMane(String mane) {
        this.mane = mane;
    }

    public void setAge(int age) {
        this.age = age;
    }

    @Override
    public String toString() {
        return "ID: " + id + " | Tên: " + mane + " | Tuổi: " + age;
    }
}
