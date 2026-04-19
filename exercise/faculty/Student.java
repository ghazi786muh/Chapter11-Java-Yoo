package exercise.faculty;

public class Student extends Person {
    private String classStatus;
    public static final String FRESHMAN  = "Freshman";
    public static final String SOPHOMORE = "Sophomore";
    public static final String JUNIOR    = "Junior";
    public static final String SENIOR    = "Senior";

    public Student() {
        super();
        this.classStatus = "Unknown";
    }
    public Student(String name, String address, String phoneNumber, String emailAddress, String classStatus) {
        super(name, address, phoneNumber, emailAddress);
        this.classStatus = classStatus;
    }

    public String getClassStatus() {return classStatus;}
    public void setClassStatus(String classStatus) {this.classStatus = classStatus;}

    @Override
    public String toString() {
        return "Student: " + getName();
    }
}
