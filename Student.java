package session07_btvn4;

public class Student {
    // Thuoc tinh
    private String name;
    private int age;
    private String className;
    private double avgScore;

    // Ham khoi tao mac dinh
    public Student(){

    }

    // Ham khoi tao co tham so
    public Student(String name, int age, String className, double avgScore){
        this.name = name;
        this.age = age;
        this.className = className;
        this.avgScore = avgScore;
    }

    // Phuong thuc

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public int getAge() {
        return age;
    }

    public void setAge(int age) {
        this.age = age;
    }

    public String getClassName() {
        return className;
    }

    public void setClassName(String className) {
        this.className = className;
    }

    public double getAvgScore() {
        return avgScore;
    }

    public void setAvgScore(double avgScore) {
        this.avgScore = avgScore;
    }


    // Hien thi thong tin
    @Override
    public String toString() {
        return "Tên: " + name + ", Tuổi: " + age + ", Lớp: " + className + ", Điểm trung bình: " + avgScore;
    }
}