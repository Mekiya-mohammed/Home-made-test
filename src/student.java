public class student {

    private String id;
    private String name;
    private String department;
    private double gpa;

    public student(String id, String name, String department, double gpa) {
        this.id = id;
        this.name = name;
        this.department = department;
        this.gpa = gpa;
    }

    public String getId() {
        return id;
    }

    public String toString() {
        return id + "," + name + "," + department + "," + gpa;
    }
}