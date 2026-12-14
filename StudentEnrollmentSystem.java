public class StudentEnrollmentSystem {
    String studentName;
    int rollnumber;
    String course;

    StudentEnrollmentSystem()
    {
        studentName = "Unknown";
        rollnumber = 0;
        course = "Unknown";
    }
    StudentEnrollmentSystem(String name, int roll, String courseName)
    {
        studentName = name;
        rollnumber = roll;
        course = courseName;
    }

    void StudentDetails()
    {
        System.out.println("Student name:"+studentName);
        System.out.println("Student roll number:"+rollnumber);
        System.out.println("Student course:"+course);
    }

    public static void main(String[] args)
    {
        StudentEnrollmentSystem Student1 = new StudentEnrollmentSystem();
        Student1.StudentDetails();

        StudentEnrollmentSystem Student2 = new StudentEnrollmentSystem("teja", 48, "Computer Science");
        Student2.StudentDetails();

    }
}
