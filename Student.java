/*

Name: Dylan DiRosa

Email: ddirosa898@students.camdencc.edu

References:

Collaborated with:

*/

public class Student {
    private String name;
    private double gpa;
    private int enrollmentYear;
    private int graduationYear;
    private int enrollmentDuration;

    public Student(String name, double gpa, int enrollmentYear, int graduationYear) {
        this.name = name;
        this.gpa = gpa;
        this.enrollmentYear = enrollmentYear;
        this.graduationYear = graduationYear;
        this.enrollmentDuration = graduationYear - enrollmentYear;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public double getGpa() {
        return gpa;
    }

    public void setGpa(double gpa) {
        this.gpa = gpa;
    }

    public int getEnrollmentYear() {
        return enrollmentYear;
    }

    public void setEnrollmentYear(int enrollmentYear) {
        this.enrollmentYear = enrollmentYear;
        enrollmentDuration = graduationYear - enrollmentYear;
    }

    public int getGraduationYear() {
        return graduationYear;
    }

    public void setGraduationYear(int graduationYear) {
        this.graduationYear = graduationYear;
        enrollmentDuration = graduationYear - enrollmentYear;
    }

    public int getEnrollmentDuration() {
        return enrollmentDuration;
    }

    public void setEnrollmentDuration(int enrollmentDuration) {
        this.enrollmentDuration = enrollmentDuration;
    }

    public void printInfo() {
        System.out.println("Name: " + name);
        System.out.println("GPA: " + gpa);
        System.out.println("Enrollment Year: " + enrollmentYear);
        System.out.println("Graduation Year: " + graduationYear);
        System.out.println("Enrollment Duration: " + enrollmentDuration);
        System.out.println();
    }
}
